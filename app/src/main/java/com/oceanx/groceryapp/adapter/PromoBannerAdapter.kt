package com.oceanx.groceryapp.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.oceanx.groceryapp.data.model.PromoBanner
import com.oceanx.groceryapp.databinding.ItemPromoBannerBinding

class PromoBannerAdapter(
    private val banners: List<PromoBanner>,
    private val onBannerClick: (PromoBanner) -> Unit
) : RecyclerView.Adapter<PromoBannerAdapter.BannerViewHolder>() {

    inner class BannerViewHolder(val binding: ItemPromoBannerBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BannerViewHolder {
        val binding = ItemPromoBannerBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return BannerViewHolder(binding)
    }

    override fun onBindViewHolder(holder: BannerViewHolder, position: Int) {
        val banner = banners[position]
        with(holder.binding) {
            tvPromoTitle.text = banner.title
            tvPromoSubtitle.text = banner.subtitle
            btnPromoAction.text = banner.actionText

            // Set gradient background
            gradientBg.background = ContextCompat.getDrawable(root.context, banner.gradientDrawable)

            root.setOnClickListener { onBannerClick(banner) }
            btnPromoAction.setOnClickListener { onBannerClick(banner) }
        }
    }

    override fun getItemCount(): Int = banners.size
}
