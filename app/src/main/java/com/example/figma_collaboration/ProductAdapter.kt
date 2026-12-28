package com.example.figma_collaboration

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.*
import androidx.recyclerview.widget.RecyclerView

class ProductAdapter(private val items: MutableList<Product>) :
    RecyclerView.Adapter<ProductAdapter.VH>() {

    class VH(view: View) : RecyclerView.ViewHolder(view) {
        val ivHeart: ImageView = view.findViewById(R.id.ivHeart)
        val ivProduct: ImageView = view.findViewById(R.id.ivProduct)
        val tvTitle: TextView = view.findViewById(R.id.tvTitle)
        val tvPrice: TextView = view.findViewById(R.id.tvPrice)
        val tvRating: TextView = view.findViewById(R.id.tvRating)
        val btnAddToCart: Button = view.findViewById(R.id.btnAddToCart)
        val layoutQty: LinearLayout = view.findViewById(R.id.layoutQty)
        val tvQty: TextView = view.findViewById(R.id.tvQty)
        val btnMinus: FrameLayout = view.findViewById(R.id.btnMinus)
        val btnPlus: FrameLayout = view.findViewById(R.id.btnPlus)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val v = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_product, parent, false)
        return VH(v)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val item = items[position]
        holder.tvTitle.text = item.title
        holder.tvPrice.text = item.price
        holder.tvRating.text = item.rating
        holder.ivProduct.setImageResource(item.imageRes)

        // Heart toggle
        holder.ivHeart.setColorFilter(
            if (item.isFavorite) Color.RED else Color.LTGRAY
        )
        holder.ivHeart.setOnClickListener {
            item.isFavorite = !item.isFavorite
            notifyItemChanged(position)
        }

        fun updateUI() {
            if (item.quantity > 0) {
                holder.btnAddToCart.visibility = View.GONE
                holder.layoutQty.visibility = View.VISIBLE
                holder.tvQty.text = item.quantity.toString()
            } else {
                holder.btnAddToCart.visibility = View.VISIBLE
                holder.layoutQty.visibility = View.GONE
            }
        }

        updateUI()

        holder.btnAddToCart.setOnClickListener {
            item.quantity = 1
            updateUI()
        }
        holder.btnPlus.setOnClickListener {
            item.quantity++
            updateUI()
        }
        holder.btnMinus.setOnClickListener {
            if (item.quantity > 0) item.quantity--
            updateUI()
        }
    }

    override fun getItemCount() = items.size
}