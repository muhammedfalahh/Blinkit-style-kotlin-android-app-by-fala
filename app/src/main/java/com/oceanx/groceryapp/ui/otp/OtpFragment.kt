package com.oceanx.groceryapp.ui.otp

import android.os.Bundle
import android.os.CountDownTimer
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import com.oceanx.groceryapp.R
import com.oceanx.groceryapp.animation.AnimUtils
import com.oceanx.groceryapp.databinding.FragmentOtpBinding
import com.oceanx.groceryapp.utils.Constants
import com.oceanx.groceryapp.utils.gone
import com.oceanx.groceryapp.utils.show
import com.oceanx.groceryapp.viewmodel.AuthViewModel

class OtpFragment : Fragment() {

    private var _binding: FragmentOtpBinding? = null
    private val binding get() = _binding!!
    private val authViewModel: AuthViewModel by activityViewModels()
    private var resendTimer: CountDownTimer? = null

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentOtpBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val phoneNumber = arguments?.getString("phoneNumber") ?: ""
        binding.tvSubtitle.text = "${getString(R.string.otp_subtitle)} +91 $phoneNumber"

        setupOtpInputs()
        setupListeners()
        observeViewModel()
        startResendTimer()

        AnimUtils.addTouchScale(binding.btnVerify)
    }

    private fun setupOtpInputs() {
        val otpFields = listOf(binding.etOtp1, binding.etOtp2, binding.etOtp3, binding.etOtp4)

        otpFields.forEachIndexed { index, editText ->
            editText.addTextChangedListener(object : TextWatcher {
                override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
                override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                    if (s?.length == 1 && index < otpFields.size - 1) {
                        otpFields[index + 1].requestFocus()
                    }
                }
                override fun afterTextChanged(s: Editable?) {}
            })

            editText.setOnKeyListener { _, keyCode, event ->
                if (keyCode == android.view.KeyEvent.KEYCODE_DEL &&
                    editText.text.isEmpty() && index > 0 &&
                    event.action == android.view.KeyEvent.ACTION_DOWN
                ) {
                    otpFields[index - 1].apply {
                        requestFocus()
                        setText("")
                    }
                    true
                } else {
                    false
                }
            }
        }
    }

    private fun setupListeners() {
        binding.btnBack.setOnClickListener {
            findNavController().popBackStack()
        }

        binding.btnVerify.setOnClickListener {
            val otp = "${binding.etOtp1.text}${binding.etOtp2.text}${binding.etOtp3.text}${binding.etOtp4.text}"
            authViewModel.verifyOtp(otp)
        }

        binding.tvResend.setOnClickListener {
            startResendTimer()
        }
    }

    private fun observeViewModel() {
        authViewModel.otpVerified.observe(viewLifecycleOwner) { verified ->
            if (verified) {
                binding.tvError.gone()
                findNavController().navigate(R.id.action_otp_to_home)
            }
        }

        authViewModel.otpError.observe(viewLifecycleOwner) { error ->
            if (error != null) {
                binding.tvError.text = error
                binding.tvError.show()
                // Shake animation on error
                binding.tvError.animate()
                    .translationX(10f)
                    .setDuration(50)
                    .withEndAction {
                        binding.tvError.animate()
                            .translationX(-10f)
                            .setDuration(50)
                            .withEndAction {
                                binding.tvError.animate()
                                    .translationX(0f)
                                    .setDuration(50)
                                    .start()
                            }
                            .start()
                    }
                    .start()
            }
        }
    }

    private fun startResendTimer() {
        binding.tvResend.isEnabled = false
        resendTimer?.cancel()
        resendTimer = object : CountDownTimer(
            Constants.OTP_RESEND_TIMEOUT * 1000L,
            1000
        ) {
            override fun onTick(millisUntilFinished: Long) {
                val seconds = millisUntilFinished / 1000
                binding.tvResend.text = getString(R.string.otp_resend, seconds.toInt())
            }

            override fun onFinish() {
                binding.tvResend.text = getString(R.string.otp_resend_now)
                binding.tvResend.isEnabled = true
                binding.tvResend.setTextColor(
                    resources.getColor(R.color.primary, requireContext().theme)
                )
            }
        }.start()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        resendTimer?.cancel()
        _binding = null
    }
}
