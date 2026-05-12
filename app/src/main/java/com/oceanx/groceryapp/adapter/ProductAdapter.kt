package com.oceanx.groceryapp.adapter

import android.graphics.Paint
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.bumptech.glide.load.resource.drawable.DrawableTransitionOptions
import com.oceanx.groceryapp.R
import com.oceanx.groceryapp.animation.AnimUtils
import com.oceanx.groceryapp.data.model.Product
import com.oceanx.groceryapp.databinding.ItemProductBinding
import com.oceanx.groceryapp.utils.gone
import com.oceanx.groceryapp.utils.show
import com.oceanx.groceryapp.utils.toCurrency

class ProductAdapter(
    private val onAddClick: (Product) -> Unit,
    private val onQuantityChange: (Int, Int) -> Unit
) : ListAdapter<Product, ProductAdapter.ProductViewHolder>(ProductDiffCallback()) {

    inner class ProductViewHolder(val binding: ItemProductBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProductViewHolder {
        val binding = ItemProductBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ProductViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ProductViewHolder, position: Int) {
        val product = getItem(position)
        with(holder.binding) {
            tvProductName.text = product.name
            tvUnit.text = product.unit
            tvPrice.text = product.price.toCurrency()

            // Load image from URL with Glide, fallback to drawable
            if (product.imageUrl.isNotEmpty()) {
                Glide.with(ivProduct.context)
                    .load(product.imageUrl)
                    .transition(DrawableTransitionOptions.withCrossFade(300))
                    .placeholder(product.image)
                    .error(product.image)
                    .centerInside()
                    .into(ivProduct)
            } else {
                ivProduct.setImageResource(product.image)
            }

            // Discount badge
            if (product.discount > 0) {
                tvDiscount.text = root.context.getString(R.string.off_format, product.discount)
                tvDiscount.show()
                tvOriginalPrice.text = product.originalPrice.toCurrency()
                tvOriginalPrice.paintFlags = tvOriginalPrice.paintFlags or Paint.STRIKE_THRU_TEXT_FLAG
                tvOriginalPrice.show()
            } else {
                tvDiscount.gone()
                tvOriginalPrice.gone()
            }

            // Quantity state
            if (product.quantity > 0) {
                btnAdd.gone()
                quantitySelector.show()
                tvQuantity.text = product.quantity.toString()
            } else {
                btnAdd.show()
                quantitySelector.gone()
            }

            // Touch feedback
            AnimUtils.addTouchScale(root)

            // Add to cart
            btnAdd.setOnClickListener {
                AnimUtils.morphToSelector(btnAdd, quantitySelector)
                tvQuantity.text = "1"
                onAddClick(product)
            }

            // Quantity controls
            btnPlus.setOnClickListener {
                val newQty = product.quantity + 1
                tvQuantity.text = newQty.toString()
                AnimUtils.pulseView(tvQuantity)
                onQuantityChange(product.id, newQty)
            }

            btnMinus.setOnClickListener {
                val newQty = product.quantity - 1
                if (newQty <= 0) {
                    AnimUtils.morphToSelector(quantitySelector, btnAdd)
                    onQuantityChange(product.id, 0)
                } else {
                    tvQuantity.text = newQty.toString()
                    AnimUtils.pulseView(tvQuantity)
                    onQuantityChange(product.id, newQty)
                }
            }
        }
    }

    class ProductDiffCallback : DiffUtil.ItemCallback<Product>() {
        override fun areItemsTheSame(oldItem: Product, newItem: Product): Boolean =
            oldItem.id == newItem.id

        override fun areContentsTheSame(oldItem: Product, newItem: Product): Boolean =
            oldItem == newItem
    }
}
