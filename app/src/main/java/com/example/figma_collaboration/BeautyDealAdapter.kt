package com.example.figma_collaboration

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

data class BeautyDeal(
    val brandImage: Int,
    val offer: String
)

class BeautyDealAdapter(private val deals: List<BeautyDeal>) :
    RecyclerView.Adapter<BeautyDealAdapter.VH>() {

    class VH(view: View) : RecyclerView.ViewHolder(view) {
        val ivBeautyBrand: ImageView = view.findViewById(R.id.ivBeautyBrand)
        val tvBeautyOffer: TextView = view.findViewById(R.id.tvBeautyOffer)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val v = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_beauty_deal, parent, false)
        return VH(v)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val deal = deals[position]
        holder.ivBeautyBrand.setImageResource(deal.brandImage)
        holder.tvBeautyOffer.text = deal.offer
    }

    override fun getItemCount() = deals.size
}