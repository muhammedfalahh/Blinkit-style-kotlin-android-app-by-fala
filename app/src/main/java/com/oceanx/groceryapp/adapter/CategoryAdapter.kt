package com.oceanx.groceryapp.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.oceanx.groceryapp.R
import com.oceanx.groceryapp.animation.AnimUtils
import com.oceanx.groceryapp.data.model.Category
import com.oceanx.groceryapp.databinding.ItemCategoryBinding

class CategoryAdapter(
    private val onCategoryClick: (Category) -> Unit
) : RecyclerView.Adapter<CategoryAdapter.ViewHolder>() {

    private var categories: List<Category> = emptyList()
    private var selectedCategory: String? = null

    inner class ViewHolder(val binding: ItemCategoryBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(category: Category, position: Int) {
            binding.tvCategoryName.text = category.name
            binding.ivCategoryIcon.setImageResource(category.icon)

            val bgColor = ContextCompat.getColor(binding.root.context, category.bgColor)
            binding.iconCard.setCardBackgroundColor(bgColor)

            val isSelected = category.name == selectedCategory

            if (isSelected) {
                binding.tvCategoryName.setTextColor(
                    ContextCompat.getColor(binding.root.context, category.color)
                )
                binding.tvCategoryName.textSize = 11f
                binding.root.scaleX = 1.08f
                binding.root.scaleY = 1.08f
            } else {
                binding.tvCategoryName.setTextColor(
                    ContextCompat.getColor(binding.root.context, R.color.text_secondary)
                )
                binding.tvCategoryName.textSize = 10f
                binding.root.scaleX = 1f
                binding.root.scaleY = 1f
            }

            AnimUtils.addTouchScale(binding.root)

            binding.root.setOnClickListener {
                onCategoryClick(category)
            }

            AnimUtils.staggeredFadeIn(binding.root, position)
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemCategoryBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(categories[position], position)
    }

    override fun getItemCount(): Int = categories.size

    fun submitList(newCategories: List<Category>) {
        categories = newCategories
        notifyDataSetChanged()
    }

    fun setSelectedCategory(name: String?) {
        selectedCategory = name
        notifyDataSetChanged()
    }
}
