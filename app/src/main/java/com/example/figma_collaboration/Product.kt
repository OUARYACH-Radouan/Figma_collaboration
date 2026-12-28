package com.example.figma_collaboration

import android.content.res.Resources
import androidx.core.content.res.use
import androidx.lifecycle.ViewModel

data class Product(
    val name: String,
    val image: Int,
    val category: String,
    val price: Int,
    val rating: Float,
    val discount: Int,
    var quantity: Int,
    var favorite: Boolean
)

class ShopModel : ViewModel() {
    var products = emptyList<Product>()
    var category: String? = null
    var repeatOrder = false

    fun load(resources: Resources) {
        if (products.isNotEmpty()) return
        resources.obtainTypedArray(R.array.catalog).use { catalog ->
            products = List(catalog.length()) { index ->
                val id = catalog.getResourceId(index, 0)
                resources.obtainTypedArray(id).use { row ->
                    Product(
                        name = row.getString(0).orEmpty(),
                        image = row.getResourceId(1, 0),
                        category = row.getString(2).orEmpty(),
                        price = row.getInt(3, 0),
                        rating = row.getFloat(4, 0f),
                        discount = row.getInt(5, 0),
                        quantity = row.getInt(6, 0),
                        favorite = row.getBoolean(7, false)
                    )
                }
            }
        }
    }
}
