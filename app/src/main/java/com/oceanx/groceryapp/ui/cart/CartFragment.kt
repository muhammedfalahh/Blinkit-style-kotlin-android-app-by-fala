package com.oceanx.groceryapp.ui.cart

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.oceanx.groceryapp.GroceryApp
import com.oceanx.groceryapp.R
import com.oceanx.groceryapp.adapter.CartAdapter
import com.oceanx.groceryapp.animation.AnimUtils
import com.oceanx.groceryapp.data.repository.CartRepository
import com.oceanx.groceryapp.databinding.FragmentCartBinding
import com.oceanx.groceryapp.utils.ViewModelFactory
import com.oceanx.groceryapp.utils.gone
import com.oceanx.groceryapp.utils.show
import com.oceanx.groceryapp.utils.toCurrency
import com.oceanx.groceryapp.viewmodel.CartViewModel

class CartFragment : Fragment() {

    private var _binding: FragmentCartBinding? = null
    private val binding get() = _binding!!

    private val cartViewModel: CartViewModel by activityViewModels {
        val app = requireActivity().application as GroceryApp
        ViewModelFactory(
            cartRepository = CartRepository(app.database.cartDao())
        )
    }

    private lateinit var cartAdapter: CartAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentCartBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerView()
        setupListeners()
        observeViewModel()
    }

    private fun setupRecyclerView() {
        cartAdapter = CartAdapter(
            onQuantityChange = { productId, quantity ->
                cartViewModel.updateQuantity(productId, quantity)
            },
            onRemove = { productId ->
                cartViewModel.removeItem(productId)
            }
        )
        binding.rvCartItems.apply {
            layoutManager = LinearLayoutManager(context)
            adapter = cartAdapter
        }
    }

    private fun setupListeners() {
        binding.btnBack.setOnClickListener {
            findNavController().popBackStack()
        }

        AnimUtils.addTouchScale(binding.btnCheckout)
        binding.btnCheckout.setOnClickListener {
            findNavController().navigate(R.id.action_cart_to_checkout)
        }

        binding.btnStartShopping.setOnClickListener {
            findNavController().popBackStack()
        }
    }

    private fun observeViewModel() {
        cartViewModel.cartItems.observe(viewLifecycleOwner) { items ->
            if (items.isNullOrEmpty()) {
                binding.cartContent.gone()
                binding.emptyState.show()
                AnimUtils.fadeIn(binding.emptyState)
            } else {
                binding.cartContent.show()
                binding.emptyState.gone()
                cartAdapter.submitList(items)
                binding.tvItemCount.text = getString(R.string.cart_items_count, items.sumOf { it.quantity })
            }
        }

        cartViewModel.cartTotal.observe(viewLifecycleOwner) { total ->
            val subtotal = total ?: 0.0
            val deliveryFee = cartViewModel.getDeliveryFee(subtotal)
            val grandTotal = cartViewModel.getTotal(subtotal)

            binding.tvSubtotal.text = subtotal.toCurrency()
            binding.tvDeliveryFee.text = if (deliveryFee == 0.0) getString(R.string.cart_free) else deliveryFee.toCurrency()
            binding.tvTotal.text = grandTotal.toCurrency()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
