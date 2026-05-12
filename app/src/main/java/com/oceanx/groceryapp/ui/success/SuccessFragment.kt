package com.oceanx.groceryapp.ui.success

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.os.bundleOf
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.oceanx.groceryapp.R
import com.oceanx.groceryapp.animation.AnimUtils
import com.oceanx.groceryapp.databinding.FragmentSuccessBinding

class SuccessFragment : Fragment() {

    private var _binding: FragmentSuccessBinding? = null
    private val binding get() = _binding!!

    private var orderId = ""
    private var orderTotal = ""

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentSuccessBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        orderId = arguments?.getString("orderId") ?: "UNKNOWN"
        orderTotal = arguments?.getString("orderTotal") ?: "₹0"

        binding.tvOrderId.text = getString(R.string.success_order_id, orderId)
        binding.tvTotalPaid.text = orderTotal

        playEntranceAnimations()

        AnimUtils.addTouchScale(binding.btnTrackOrder)
        AnimUtils.addTouchScale(binding.btnBackHome)

        binding.btnTrackOrder.setOnClickListener {
            val bundle = bundleOf(
                "orderId" to orderId,
                "orderTotal" to orderTotal
            )
            findNavController().navigate(R.id.action_success_to_tracking, bundle)
        }

        binding.btnBackHome.setOnClickListener {
            findNavController().navigate(R.id.action_success_to_home)
        }
    }

    private fun playEntranceAnimations() {
        binding.ivSuccessCheck.postDelayed({
            AnimUtils.animateSuccessCheck(binding.ivSuccessCheck)
        }, 200)

        binding.tvTitle.postDelayed({
            AnimUtils.slideUp(binding.tvTitle, 400)
        }, 600)

        binding.tvSubtitle.postDelayed({
            AnimUtils.slideUp(binding.tvSubtitle, 400)
        }, 800)

        binding.orderInfoCard.postDelayed({
            AnimUtils.slideUp(binding.orderInfoCard, 400)
        }, 1000)

        binding.btnTrackOrder.postDelayed({
            AnimUtils.fadeIn(binding.btnTrackOrder, 400)
        }, 1200)

        binding.btnBackHome.postDelayed({
            AnimUtils.fadeIn(binding.btnBackHome, 400)
        }, 1400)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
