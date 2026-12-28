package com.example.figma_collaboration

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.recyclerview.widget.RecyclerView

class BrandAdapter(private val brands: List<Int>) :
    RecyclerView.Adapter<BrandAdapter.VH>() {

    class VH(view: View) : RecyclerView.ViewHolder(view) {
        val ivBrand: ImageView = view.findViewById(R.id.ivBrand)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val v = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_brand, parent, false)
        return VH(v)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        holder.ivBrand.setImageResource(brands[position])
    }

    override fun getItemCount() = brands.size
}