package com.example.figma_collaboration


data class Product(
    val title: String,
    val price: String,
    val rating: String,
    var quantity: Int = 0,
    val imageRes: Int = android.R.drawable.ic_menu_gallery,
    var isFavorite: Boolean = false
)