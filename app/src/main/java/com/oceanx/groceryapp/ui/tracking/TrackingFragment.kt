package com.oceanx.groceryapp.ui.tracking

import android.os.Bundle
import android.view.Gravity
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.bumptech.glide.Glide
import com.oceanx.groceryapp.R
import com.oceanx.groceryapp.animation.AnimUtils
import com.oceanx.groceryapp.data.model.MilestoneStatus
import com.oceanx.groceryapp.data.model.TrackingMilestone
import com.oceanx.groceryapp.databinding.FragmentTrackingBinding
import com.oceanx.groceryapp.utils.ViewModelFactory
import com.oceanx.groceryapp.viewmodel.TrackingViewModel

class TrackingFragment : Fragment() {

    private var _binding: FragmentTrackingBinding? = null
    private val binding get() = _binding!!

    private val trackingViewModel: TrackingViewModel by viewModels {
        ViewModelFactory()
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentTrackingBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val orderId = arguments?.getString("orderId") ?: "OX0000"

        binding.tvOrderIdHeader.text = getString(R.string.tracking_order_id, orderId)

        binding.btnBack.setOnClickListener { findNavController().popBackStack() }

        AnimUtils.addTouchScale(binding.btnBackHome)
        binding.btnBackHome.setOnClickListener {
            findNavController().navigate(R.id.action_tracking_to_home)
        }

        observeViewModel()
        trackingViewModel.startTracking(orderId)
    }

    private fun observeViewModel() {
        trackingViewModel.progressPercent.observe(viewLifecycleOwner) { progress ->
            binding.routeView.setProgress(progress)
        }

        trackingViewModel.trackingState.observe(viewLifecycleOwner) { state ->
            // Update ETA
            binding.tvEtaTime.text = state.estimatedMinutes.toString()

            // Update driver info
            binding.tvDriverName.text = state.driverName
            binding.tvDriverRating.text = state.driverRating

            Glide.with(this)
                .load(state.driverImageUrl)
                .circleCrop()
                .placeholder(R.drawable.ic_person)
                .into(binding.ivDriverAvatar)

            // Update timeline
            buildTimeline(state.milestones)
        }
    }

    private fun buildTimeline(milestones: List<TrackingMilestone>) {
        binding.timelineContainer.removeAllViews()

        milestones.forEachIndexed { index, milestone ->
            val itemView = createTimelineItem(milestone, index == milestones.lastIndex)
            binding.timelineContainer.addView(itemView)
        }
    }

    private fun createTimelineItem(milestone: TrackingMilestone, isLast: Boolean): View {
        val ctx = requireContext()
        val dp = resources.displayMetrics.density

        val container = LinearLayout(ctx).apply {
            orientation = LinearLayout.HORIZONTAL
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            )
            gravity = Gravity.TOP
        }

        // Timeline dot + line column
        val dotColumn = LinearLayout(ctx).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER_HORIZONTAL
            layoutParams = LinearLayout.LayoutParams(
                (32 * dp).toInt(),
                LinearLayout.LayoutParams.WRAP_CONTENT
            )
        }

        val dotSize = (14 * dp).toInt()
        val dot = View(ctx).apply {
            layoutParams = LinearLayout.LayoutParams(dotSize, dotSize).apply {
                topMargin = (4 * dp).toInt()
            }
            background = ContextCompat.getDrawable(ctx, R.drawable.bg_badge)
            background?.setTint(
                when (milestone.status) {
                    MilestoneStatus.COMPLETED -> ContextCompat.getColor(ctx, R.color.tracking_completed)
                    MilestoneStatus.ACTIVE -> ContextCompat.getColor(ctx, R.color.tracking_active)
                    MilestoneStatus.PENDING -> ContextCompat.getColor(ctx, R.color.tracking_pending)
                }
            )
        }
        dotColumn.addView(dot)

        if (!isLast) {
            val line = View(ctx).apply {
                layoutParams = LinearLayout.LayoutParams(
                    (3 * dp).toInt(),
                    (40 * dp).toInt()
                ).apply {
                    topMargin = (4 * dp).toInt()
                }
                setBackgroundColor(
                    if (milestone.status == MilestoneStatus.COMPLETED)
                        ContextCompat.getColor(ctx, R.color.tracking_completed)
                    else
                        ContextCompat.getColor(ctx, R.color.tracking_pending)
                )
            }
            dotColumn.addView(line)
        }

        container.addView(dotColumn)

        // Text column
        val textColumn = LinearLayout(ctx).apply {
            orientation = LinearLayout.VERTICAL
            layoutParams = LinearLayout.LayoutParams(
                0,
                LinearLayout.LayoutParams.WRAP_CONTENT,
                1f
            ).apply {
                marginStart = (8 * dp).toInt()
                bottomMargin = (16 * dp).toInt()
            }
        }

        val title = TextView(ctx).apply {
            text = milestone.title
            setTextColor(ContextCompat.getColor(ctx,
                if (milestone.status == MilestoneStatus.PENDING) R.color.text_hint else R.color.text_primary
            ))
            textSize = 14f
            if (milestone.status == MilestoneStatus.ACTIVE) {
                setTypeface(typeface, android.graphics.Typeface.BOLD)
            }
        }
        textColumn.addView(title)

        val desc = TextView(ctx).apply {
            text = milestone.description
            setTextColor(ContextCompat.getColor(ctx, R.color.text_secondary))
            textSize = 12f
        }
        textColumn.addView(desc)

        if (milestone.time.isNotEmpty()) {
            val time = TextView(ctx).apply {
                text = milestone.time
                setTextColor(ContextCompat.getColor(ctx, R.color.text_hint))
                textSize = 11f
                setPadding(0, (2 * dp).toInt(), 0, 0)
            }
            textColumn.addView(time)
        }

        container.addView(textColumn)
        return container
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
