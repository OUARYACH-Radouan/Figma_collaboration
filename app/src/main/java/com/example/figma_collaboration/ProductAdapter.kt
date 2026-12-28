package com.example.figma_collaboration

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.core.view.isVisible
import androidx.recyclerview.widget.RecyclerView

class ProductAdapter :
    RecyclerView.Adapter<ProductAdapter.Holder>() {

    private var items = emptyList<Product>()

    fun show(products: List<Product>) {
        items = products
        notifyDataSetChanged()
    }

    class Holder(view: View) : RecyclerView.ViewHolder(view) {
        val photo: ImageView = view.findViewById(R.id.photo)
        val name: TextView = view.findViewById(R.id.name)
        val price: TextView = view.findViewById(R.id.price)
        val rating: TextView = view.findViewById(R.id.rating)
        val heart: ImageView = view.findViewById(R.id.heart)
        val discount: TextView = view.findViewById(R.id.discount)
        val sale: View = view.findViewById(R.id.sale)
        val controls: View = view.findViewById(R.id.controls)
        val count: TextView = view.findViewById(R.id.count)
        val plus: View = view.findViewById(R.id.plus)
        val minus: View = view.findViewById(R.id.minus)
        val add: View = view.findViewById(R.id.add)
    }

    override fun getItemCount() = items.size

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): Holder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_product, parent, false)
        return Holder(view)
    }

    override fun onBindViewHolder(holder: Holder, position: Int) {
        val product = items[position]
        val context = holder.itemView.context
        with(holder) {
            photo.setImageResource(product.image)
            name.text = product.name
            price.text = context.getString(R.string.price, product.price)
            rating.text = product.rating.toString()
            sale.isVisible = product.discount > 0
            discount.isVisible = sale.isVisible
            discount.text = context.getString(R.string.sale, product.discount)
            heart.setImageResource(if (product.favorite) R.drawable.ic_shop_liked else R.drawable.ic_shop_heart)
            heart.contentDescription = context.getString(
                if (product.favorite) R.string.remove_fav else R.string.add_fav
            )
            heart.setOnClickListener {
                product.favorite = !product.favorite
                notifyItemChanged(holder.bindingAdapterPosition)
            }
            add.isVisible = product.quantity == 0
            controls.isVisible = product.quantity > 0
            count.text = product.quantity.toString()
            add.setOnClickListener {
                product.quantity = 1
                notifyItemChanged(holder.bindingAdapterPosition)
            }
            plus.setOnClickListener {
                product.quantity++
                notifyItemChanged(holder.bindingAdapterPosition)
            }
            minus.setOnClickListener {
                product.quantity = (product.quantity - 1).coerceAtLeast(0)
                notifyItemChanged(holder.bindingAdapterPosition)
            }
        }
    }
}
