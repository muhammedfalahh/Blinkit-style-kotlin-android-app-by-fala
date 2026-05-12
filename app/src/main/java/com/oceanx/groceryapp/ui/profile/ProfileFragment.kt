package com.oceanx.groceryapp.ui.profile

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.app.AppCompatDelegate
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.bumptech.glide.Glide
import com.oceanx.groceryapp.R
import com.oceanx.groceryapp.adapter.PastOrderAdapter
import com.oceanx.groceryapp.animation.AnimUtils
import com.oceanx.groceryapp.databinding.FragmentProfileBinding
import com.oceanx.groceryapp.utils.ViewModelFactory
import com.oceanx.groceryapp.viewmodel.ProfileViewModel

class ProfileFragment : Fragment() {

    private var _binding: FragmentProfileBinding? = null
    private val binding get() = _binding!!

    private val profileViewModel: ProfileViewModel by viewModels {
        ViewModelFactory()
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentProfileBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupListeners()
        observeViewModel()
    }

    private fun setupListeners() {
        binding.switchDarkMode.setOnCheckedChangeListener { _, isChecked ->
            AppCompatDelegate.setDefaultNightMode(
                if (isChecked) AppCompatDelegate.MODE_NIGHT_YES
                else AppCompatDelegate.MODE_NIGHT_NO
            )
        }

        AnimUtils.addTouchScale(binding.btnLogout)
        binding.btnLogout.setOnClickListener {
            profileViewModel.logout()
        }

        // Set dark mode switch to current state
        val currentNightMode = AppCompatDelegate.getDefaultNightMode()
        binding.switchDarkMode.isChecked = currentNightMode == AppCompatDelegate.MODE_NIGHT_YES
    }

    private fun observeViewModel() {
        profileViewModel.userProfile.observe(viewLifecycleOwner) { profile ->
            binding.tvName.text = profile.name
            binding.tvEmail.text = profile.email

            Glide.with(this)
                .load(profile.imageUrl)
                .circleCrop()
                .placeholder(R.drawable.ic_person)
                .into(binding.ivAvatar)
        }

        profileViewModel.pastOrders.observe(viewLifecycleOwner) { orders ->
            if (orders != null && orders.isNotEmpty()) {
                val adapter = PastOrderAdapter(orders) { order ->
                    // Reorder — just show a toast for now
                    android.widget.Toast.makeText(
                        context,
                        "Reordering ${order.orderId}…",
                        android.widget.Toast.LENGTH_SHORT
                    ).show()
                }
                binding.rvPastOrders.layoutManager = LinearLayoutManager(context)
                binding.rvPastOrders.adapter = adapter
            }
        }

        profileViewModel.isLoggedOut.observe(viewLifecycleOwner) { loggedOut ->
            if (loggedOut) {
                profileViewModel.resetLogout()
                findNavController().navigate(R.id.action_profile_to_login)
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
