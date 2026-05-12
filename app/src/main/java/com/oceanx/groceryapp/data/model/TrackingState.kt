package com.oceanx.groceryapp.data.model

data class TrackingState(
    val orderId: String,
    val status: DeliveryStatus,
    val driverName: String,
    val driverPhone: String,
    val driverRating: String,
    val driverImageUrl: String,
    val estimatedMinutes: Int,
    val milestones: List<TrackingMilestone>
)

data class TrackingMilestone(
    val title: String,
    val description: String,
    val time: String,
    val status: MilestoneStatus
)

enum class DeliveryStatus {
    PREPARING, PICKED_UP, ON_THE_WAY, ARRIVING, DELIVERED
}

enum class MilestoneStatus {
    COMPLETED, ACTIVE, PENDING
}
