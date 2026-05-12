package com.oceanx.groceryapp.ui.home

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.LinearLayout
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.viewpager2.widget.ViewPager2
import com.oceanx.groceryapp.GroceryApp
import com.oceanx.groceryapp.R
import com.oceanx.groceryapp.adapter.CategoryAdapter
import com.oceanx.groceryapp.adapter.ProductAdapter
import com.oceanx.groceryapp.adapter.PromoBannerAdapter
import com.oceanx.groceryapp.animation.AnimUtils
import com.oceanx.groceryapp.data.repository.CartRepository
import com.oceanx.groceryapp.data.repository.ProductRepository
import com.oceanx.groceryapp.databinding.FragmentHomeBinding
import com.oceanx.groceryapp.utils.ViewModelFactory
import com.oceanx.groceryapp.utils.gone
import com.oceanx.groceryapp.utils.onTextChanged
import com.oceanx.groceryapp.utils.show
import com.oceanx.groceryapp.viewmodel.HomeViewModel

class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    private val homeViewModel: HomeViewModel by activityViewModels {
        val app = requireActivity().application as GroceryApp
        ViewModelFactory(
            productRepository = ProductRepository(),
            cartRepository = CartRepository(app.database.cartDao())
        )
    }

    private lateinit var categoryAdapter: CategoryAdapter
    private lateinit var productAdapter: ProductAdapter

    private val autoScrollHandler = Handler(Looper.getMainLooper())
    private var autoScrollRunnable: Runnable? = null
    private var currentBannerPage = 0
    private var totalBannerPages = 0

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupAdapters()
        setupListeners()
        observeViewModel()
    }

    private fun setupAdapters() {
        // Categories
        categoryAdapter = CategoryAdapter { category ->
            homeViewModel.selectCategory(category.name)
        }
        binding.rvCategories.apply {
            layoutManager = LinearLayoutManager(context, LinearLayoutManager.HORIZONTAL, false)
            adapter = categoryAdapter
        }

        // Products grid
        productAdapter = ProductAdapter(
            onAddClick = { product -> homeViewModel.addToCart(product) },
            onQuantityChange = { productId, qty -> homeViewModel.updateProductQuantity(productId, qty) }
        )
        binding.rvProducts.apply {
            layoutManager = GridLayoutManager(context, 2)
            adapter = productAdapter
            itemAnimator = null
        }
    }

    private fun setupListeners() {
        // Search
        binding.etSearch.onTextChanged { query ->
            homeViewModel.setSearchQuery(query)
        }

        // Cart click
        binding.cartContainer.setOnClickListener {
            findNavController().navigate(R.id.action_home_to_cart)
        }

        // Pull to refresh
        binding.swipeRefresh.setColorSchemeResources(R.color.primary)
        binding.swipeRefresh.setOnRefreshListener {
            homeViewModel.refreshProducts()
            binding.swipeRefresh.postDelayed({
                binding.swipeRefresh.isRefreshing = false
            }, 1500)
        }
    }

    private fun observeViewModel() {
        homeViewModel.isLoading.observe(viewLifecycleOwner) { isLoading ->
            if (isLoading) {
                binding.shimmerContainer.show()
                binding.shimmerContainer.let {
                    (it as? com.facebook.shimmer.ShimmerFrameLayout)?.startShimmer()
                }
                binding.contentContainer.gone()
            } else {
                binding.shimmerContainer.let {
                    (it as? com.facebook.shimmer.ShimmerFrameLayout)?.stopShimmer()
                }
                binding.shimmerContainer.gone()
                binding.contentContainer.show()
                AnimUtils.fadeIn(binding.contentContainer, 400)
            }
        }

        homeViewModel.categories.observe(viewLifecycleOwner) { categories ->
            categoryAdapter.submitList(categories)
        }

        homeViewModel.filteredProducts.observe(viewLifecycleOwner) { products ->
            if (products.isNullOrEmpty()) {
                binding.rvProducts.gone()
                binding.emptyState.show()
            } else {
                binding.rvProducts.show()
                binding.emptyState.gone()
                productAdapter.submitList(products)
            }
        }

        homeViewModel.selectedCategory.observe(viewLifecycleOwner) { category ->
            categoryAdapter.setSelectedCategory(category)
        }

        homeViewModel.cartItemCount.observe(viewLifecycleOwner) { count ->
            val total = count ?: 0
            if (total > 0) {
                binding.tvCartBadge.text = total.toString()
                binding.tvCartBadge.show()
                AnimUtils.bounceIn(binding.tvCartBadge)
            } else {
                binding.tvCartBadge.gone()
            }
        }

        homeViewModel.promoBanners.observe(viewLifecycleOwner) { banners ->
            if (banners != null && banners.isNotEmpty()) {
                setupCarousel(banners.size)
                val adapter = PromoBannerAdapter(banners) { banner ->
                    homeViewModel.selectCategory(banner.category)
                }
                binding.vpPromoBanners.adapter = adapter
                totalBannerPages = banners.size
                setupCarouselIndicators(banners.size)
                startAutoScroll()
            }
        }
    }

    private fun setupCarousel(pageCount: Int) {
        binding.vpPromoBanners.offscreenPageLimit = 1
        binding.vpPromoBanners.registerOnPageChangeCallback(object : ViewPager2.OnPageChangeCallback() {
            override fun onPageSelected(position: Int) {
                currentBannerPage = position
                updateIndicators(position)
            }
        })
    }

    private fun setupCarouselIndicators(count: Int) {
        binding.indicatorContainer.removeAllViews()
        for (i in 0 until count) {
            val dot = ImageView(requireContext())
            val size = resources.getDimensionPixelSize(R.dimen.promo_indicator_size)
            val params = LinearLayout.LayoutParams(size, size).apply {
                marginStart = resources.getDimensionPixelSize(R.dimen.promo_indicator_spacing)
                marginEnd = resources.getDimensionPixelSize(R.dimen.promo_indicator_spacing)
            }
            dot.layoutParams = params
            dot.setImageDrawable(ContextCompat.getDrawable(requireContext(), R.drawable.bg_badge))
            dot.alpha = if (i == 0) 1f else 0.3f
            dot.scaleX = if (i == 0) 1.3f else 1f
            dot.scaleY = if (i == 0) 1.3f else 1f
            binding.indicatorContainer.addView(dot)
        }
    }

    private fun updateIndicators(selected: Int) {
        for (i in 0 until binding.indicatorContainer.childCount) {
            val dot = binding.indicatorContainer.getChildAt(i)
            dot.animate()
                .alpha(if (i == selected) 1f else 0.3f)
                .scaleX(if (i == selected) 1.3f else 1f)
                .scaleY(if (i == selected) 1.3f else 1f)
                .setDuration(200)
                .start()
        }
    }

    private fun startAutoScroll() {
        stopAutoScroll()
        autoScrollRunnable = object : Runnable {
            override fun run() {
                if (_binding == null) return
                if (totalBannerPages > 0) {
                    currentBannerPage = (currentBannerPage + 1) % totalBannerPages
                    binding.vpPromoBanners.setCurrentItem(currentBannerPage, true)
                }
                autoScrollHandler.postDelayed(this, 4000)
            }
        }
        autoScrollHandler.postDelayed(autoScrollRunnable!!, 4000)
    }

    private fun stopAutoScroll() {
        autoScrollRunnable?.let { autoScrollHandler.removeCallbacks(it) }
    }

    override fun onResume() {
        super.onResume()
        homeViewModel.refreshProducts()
        if (totalBannerPages > 0) startAutoScroll()
    }

    override fun onPause() {
        super.onPause()
        stopAutoScroll()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        stopAutoScroll()
        _binding = null
    }
}
