package com.oceanx.groceryapp.ui.login

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.os.bundleOf
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import com.oceanx.groceryapp.R
import com.oceanx.groceryapp.animation.AnimUtils
import com.oceanx.groceryapp.databinding.FragmentLoginBinding
import com.oceanx.groceryapp.utils.onTextChanged
import com.oceanx.groceryapp.viewmodel.AuthViewModel

class LoginFragment : Fragment() {

    private var _binding: FragmentLoginBinding? = null
    private val binding get() = _binding!!
    private val authViewModel: AuthViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentLoginBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupAnimations()
        setupListeners()
        observeViewModel()
    }

    private fun setupAnimations() {
        // Fade in elements
        AnimUtils.fadeIn(binding.ivLogo, 500)
        AnimUtils.slideUp(binding.tvTitle)
        AnimUtils.slideUp(binding.tvSubtitle)

        // Touch feedback on button
        AnimUtils.addTouchScale(binding.btnContinue)
    }

    private fun setupListeners() {
        binding.etPhone.onTextChanged { phone ->
            authViewModel.setPhoneNumber(phone)
        }

        binding.btnContinue.setOnClickListener {
            val phone = binding.etPhone.text.toString()
            val bundle = bundleOf("phoneNumber" to phone)
            findNavController().navigate(R.id.action_login_to_otp, bundle)
        }
    }

    private fun observeViewModel() {
        authViewModel.isPhoneValid.observe(viewLifecycleOwner) { isValid ->
            binding.btnContinue.isEnabled = isValid
            binding.btnContinue.alpha = if (isValid) 1f else 0.5f
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
