package com.oceanx.groceryapp.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.LinearLayout
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.bumptech.glide.load.resource.drawable.DrawableTransitionOptions
import com.oceanx.groceryapp.R
import com.oceanx.groceryapp.animation.AnimUtils
import com.oceanx.groceryapp.data.model.PastOrder
import com.oceanx.groceryapp.databinding.ItemPastOrderBinding
import com.oceanx.groceryapp.utils.toCurrency

class PastOrderAdapter(
    private val orders: List<PastOrder>,
    private val onReorderClick: (PastOrder) -> Unit
) : RecyclerView.Adapter<PastOrderAdapter.OrderViewHolder>() {

    inner class OrderViewHolder(val binding: ItemPastOrderBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): OrderViewHolder {
        val binding = ItemPastOrderBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return OrderViewHolder(binding)
    }

    override fun onBindViewHolder(holder: OrderViewHolder, position: Int) {
        val order = orders[position]
        with(holder.binding) {
            tvOrderId.text = "Order #${order.orderId}"
            tvDate.text = "${order.date} • ${order.itemCount} items"
            tvStatus.text = order.status
            tvTotal.text = order.total.toCurrency()

            AnimUtils.addTouchScale(root)

            // Build thumbnails
            thumbnailContainer.removeAllViews()
            val ctx = root.context
            val dp = ctx.resources.displayMetrics.density
            val thumbSize = (36 * dp).toInt()
            val margin = (4 * dp).toInt()

            for (item in order.items.take(3)) {
                val imageView = ImageView(ctx).apply {
                    layoutParams = LinearLayout.LayoutParams(thumbSize, thumbSize).apply {
                        marginEnd = margin
                    }
                    scaleType = ImageView.ScaleType.CENTER_CROP
                    clipToOutline = true
                    outlineProvider = object : android.view.ViewOutlineProvider() {
                        override fun getOutline(view: android.view.View, outline: android.graphics.Outline) {
                            outline.setRoundRect(0, 0, view.width, view.height, 8 * dp)
                        }
                    }
                }
                Glide.with(ctx)
                    .load(item.imageUrl)
                    .transition(DrawableTransitionOptions.withCrossFade())
                    .placeholder(R.drawable.bg_shimmer_rect)
                    .into(imageView)

                thumbnailContainer.addView(imageView)
            }

            // Show "+N more" if needed
            if (order.items.size > 3) {
                val moreText = android.widget.TextView(ctx).apply {
                    layoutParams = LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.WRAP_CONTENT,
                        thumbSize
                    )
                    text = "+${order.items.size - 3}"
                    gravity = android.view.Gravity.CENTER
                    setTextColor(ctx.getColor(R.color.text_hint))
                    textSize = 12f
                    setPadding(margin, 0, 0, 0)
                }
                thumbnailContainer.addView(moreText)
            }

            root.setOnClickListener { onReorderClick(order) }
        }
    }

    override fun getItemCount(): Int = orders.size
}
