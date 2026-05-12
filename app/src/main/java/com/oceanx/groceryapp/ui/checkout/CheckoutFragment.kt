package com.oceanx.groceryapp.ui.checkout

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.os.bundleOf
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import com.oceanx.groceryapp.GroceryApp
import com.oceanx.groceryapp.R
import com.oceanx.groceryapp.animation.AnimUtils
import com.oceanx.groceryapp.data.repository.CartRepository
import com.oceanx.groceryapp.databinding.FragmentCheckoutBinding
import com.oceanx.groceryapp.utils.Constants
import com.oceanx.groceryapp.utils.ViewModelFactory
import com.oceanx.groceryapp.utils.gone
import com.oceanx.groceryapp.utils.onTextChanged
import com.oceanx.groceryapp.utils.show
import com.oceanx.groceryapp.utils.toCurrency
import com.oceanx.groceryapp.viewmodel.CheckoutViewModel

class CheckoutFragment : Fragment() {

    private var _binding: FragmentCheckoutBinding? = null
    private val binding get() = _binding!!

    private val checkoutViewModel: CheckoutViewModel by activityViewModels {
        val app = requireActivity().application as GroceryApp
        ViewModelFactory(
            cartRepository = CartRepository(app.database.cartDao())
        )
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentCheckoutBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupListeners()
        observeViewModel()

        // Pre-fill address
        binding.etAddress.setText(Constants.DEFAULT_ADDRESS)
    }

    private fun setupListeners() {
        binding.btnBack.setOnClickListener {
            findNavController().popBackStack()
        }

        binding.etAddress.onTextChanged { address ->
            checkoutViewModel.setAddress(address)
        }

        binding.rgPayment.setOnCheckedChangeListener { _, checkedId ->
            val method = when (checkedId) {
                R.id.rbCash -> "Cash on Delivery"
                R.id.rbUpi -> "UPI Payment"
                R.id.rbCard -> "Credit / Debit Card"
                else -> "Cash on Delivery"
            }
            checkoutViewModel.setPaymentMethod(method)
        }

        AnimUtils.addTouchScale(binding.btnPlaceOrder)
        binding.btnPlaceOrder.setOnClickListener {
            checkoutViewModel.placeOrder()
        }
    }

    private fun observeViewModel() {
        checkoutViewModel.cartTotal.observe(viewLifecycleOwner) { total ->
            val subtotal = total ?: 0.0
            val deliveryFee = if (subtotal >= Constants.FREE_DELIVERY_THRESHOLD) 0.0 else Constants.DELIVERY_FEE
            binding.tvOrderTotal.text = (subtotal + deliveryFee).toCurrency()
        }

        checkoutViewModel.addressError.observe(viewLifecycleOwner) { error ->
            if (error != null) {
                binding.tvAddressError.text = error
                binding.tvAddressError.show()
            } else {
                binding.tvAddressError.gone()
            }
        }

        checkoutViewModel.order.observe(viewLifecycleOwner) { order ->
            if (order != null) {
                val bundle = bundleOf(
                    "orderId" to order.orderId,
                    "orderTotal" to order.total.toCurrency()
                )
                findNavController().navigate(R.id.action_checkout_to_success, bundle)
                checkoutViewModel.resetOrder()
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
