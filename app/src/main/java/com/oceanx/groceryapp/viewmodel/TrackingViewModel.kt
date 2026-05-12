package com.oceanx.groceryapp.viewmodel

import androidx.lifecycle.*
import com.oceanx.groceryapp.data.model.*
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class TrackingViewModel : ViewModel() {

    private val _trackingState = MutableLiveData<TrackingState>()
    val trackingState: LiveData<TrackingState> = _trackingState

    private val _progressPercent = MutableLiveData(0f)
    val progressPercent: LiveData<Float> = _progressPercent

    private var isSimulating = false

    fun startTracking(orderId: String) {
        if (isSimulating) return
        isSimulating = true

        val initialState = TrackingState(
            orderId = orderId,
            status = DeliveryStatus.PREPARING,
            driverName = "Rajesh Kumar",
            driverPhone = "+91 98765 12345",
            driverRating = "4.8 ★",
            driverImageUrl = "https://images.unsplash.com/photo-1507003211169-0a1dd7228f2d?w=200",
            estimatedMinutes = 15,
            milestones = listOf(
                TrackingMilestone("Order Confirmed", "Your order has been received", "Just now", MilestoneStatus.COMPLETED),
                TrackingMilestone("Preparing", "Store is packing your items", "", MilestoneStatus.ACTIVE),
                TrackingMilestone("Picked Up", "Driver has collected your order", "", MilestoneStatus.PENDING),
                TrackingMilestone("On the Way", "Driver is heading to you", "", MilestoneStatus.PENDING),
                TrackingMilestone("Delivered", "Enjoy your order!", "", MilestoneStatus.PENDING)
            )
        )
        _trackingState.value = initialState

        simulateDelivery(orderId)
    }

    private fun simulateDelivery(orderId: String) {
        viewModelScope.launch {
            // Phase 1: Preparing (0-20%)
            animateProgress(0f, 20f, 4000)
            updateStatus(orderId, DeliveryStatus.PREPARING, 14, 1, "2 min ago")

            // Phase 2: Picked Up (20-40%)
            delay(2000)
            animateProgress(20f, 40f, 3000)
            updateStatus(orderId, DeliveryStatus.PICKED_UP, 12, 2, "Just now")

            // Phase 3: On the Way (40-80%)
            delay(2000)
            animateProgress(40f, 80f, 6000)
            updateStatus(orderId, DeliveryStatus.ON_THE_WAY, 8, 3, "Just now")

            // Phase 4: Arriving (80-95%)
            delay(3000)
            animateProgress(80f, 95f, 4000)
            updateStatus(orderId, DeliveryStatus.ARRIVING, 2, 3, "1 min ago")

            // Phase 5: Delivered (95-100%)
            delay(3000)
            animateProgress(95f, 100f, 2000)
            updateStatus(orderId, DeliveryStatus.DELIVERED, 0, 4, "Just now")

            isSimulating = false
        }
    }

    private suspend fun animateProgress(from: Float, to: Float, durationMs: Long) {
        val steps = 30
        val stepDelay = durationMs / steps
        val stepSize = (to - from) / steps
        for (i in 1..steps) {
            delay(stepDelay)
            _progressPercent.postValue(from + stepSize * i)
        }
    }

    private fun updateStatus(
        orderId: String,
        status: DeliveryStatus,
        eta: Int,
        completedUpTo: Int,
        latestTime: String
    ) {
        val current = _trackingState.value ?: return
        val updatedMilestones = current.milestones.mapIndexed { index, milestone ->
            when {
                index < completedUpTo -> milestone.copy(
                    status = MilestoneStatus.COMPLETED,
                    time = if (milestone.time.isEmpty()) latestTime else milestone.time
                )
                index == completedUpTo -> milestone.copy(
                    status = MilestoneStatus.ACTIVE,
                    time = latestTime
                )
                else -> milestone
            }
        }
        _trackingState.postValue(current.copy(
            status = status,
            estimatedMinutes = eta,
            milestones = updatedMilestones
        ))
    }
}
