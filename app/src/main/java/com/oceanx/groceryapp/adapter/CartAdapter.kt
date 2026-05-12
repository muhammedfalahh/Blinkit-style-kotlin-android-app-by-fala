package com.oceanx.groceryapp.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.bumptech.glide.load.resource.drawable.DrawableTransitionOptions
import com.oceanx.groceryapp.animation.AnimUtils
import com.oceanx.groceryapp.data.model.CartItem
import com.oceanx.groceryapp.databinding.ItemCartBinding
import com.oceanx.groceryapp.utils.toCurrency

class CartAdapter(
    private val onQuantityChange: (Int, Int) -> Unit,
    private val onRemove: (Int) -> Unit
) : ListAdapter<CartItem, CartAdapter.CartViewHolder>(CartDiffCallback()) {

    inner class CartViewHolder(val binding: ItemCartBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CartViewHolder {
        val binding = ItemCartBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return CartViewHolder(binding)
    }

    override fun onBindViewHolder(holder: CartViewHolder, position: Int) {
        val item = getItem(position)
        with(holder.binding) {
            tvItemName.text = item.name
            tvItemUnit.text = item.unit
            tvItemPrice.text = (item.price * item.quantity).toCurrency()
            tvQuantity.text = item.quantity.toString()

            // Load image from URL with Glide
            if (item.imageUrl.isNotEmpty()) {
                Glide.with(ivItem.context)
                    .load(item.imageUrl)
                    .transition(DrawableTransitionOptions.withCrossFade(300))
                    .placeholder(item.image)
                    .error(item.image)
                    .centerInside()
                    .into(ivItem)
            } else {
                ivItem.setImageResource(item.image)
            }

            AnimUtils.addTouchScale(root)

            btnPlus.setOnClickListener {
                val newQty = item.quantity + 1
                AnimUtils.pulseView(tvQuantity)
                onQuantityChange(item.productId, newQty)
            }

            btnMinus.setOnClickListener {
                val newQty = item.quantity - 1
                if (newQty <= 0) {
                    onRemove(item.productId)
                } else {
                    AnimUtils.pulseView(tvQuantity)
                    onQuantityChange(item.productId, newQty)
                }
            }

            btnDelete.setOnClickListener {
                onRemove(item.productId)
            }
        }
    }

    class CartDiffCallback : DiffUtil.ItemCallback<CartItem>() {
        override fun areItemsTheSame(oldItem: CartItem, newItem: CartItem): Boolean =
            oldItem.productId == newItem.productId

        override fun areContentsTheSame(oldItem: CartItem, newItem: CartItem): Boolean =
            oldItem == newItem
    }
}
