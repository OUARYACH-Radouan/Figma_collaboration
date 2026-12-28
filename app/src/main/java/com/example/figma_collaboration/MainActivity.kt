package com.example.figma_collaboration

import android.graphics.Color
import android.os.Bundle
import android.widget.FrameLayout
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // 1. Top Products: 2 cards side-by-side
        val rvTopProducts = findViewById<RecyclerView>(R.id.rvTopProducts)
        val products = mutableListOf(
            Product(
                title = "Moder Chair",
                price = "₹ 3599",
                rating = "4.8",
                quantity = 0,
                imageRes = R.drawable.chair,
                isFavorite = true
            ),
            Product(
                title = "LG washing machine",
                price = "₹ 45,999",
                rating = "4.8",
                quantity = 2,
                imageRes = R.drawable.washing_machine,
                isFavorite = true
            )
        )
        rvTopProducts.layoutManager = GridLayoutManager(this, 2)
        rvTopProducts.adapter = ProductAdapter(products)

        // 2. Top Brands
        val rvBrands = findViewById<RecyclerView>(R.id.rvBrands)
        val brands = listOf(
            R.drawable.hollister_seeklogo,
            R.drawable.chanel,
            R.drawable.prada_seeklogo
        )
        rvBrands.layoutManager =
            LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        rvBrands.adapter = BrandAdapter(brands)

        // 3. Exclusive Beauty Deals (IMAGES - not strings!)
        val rvBeautyDeals = findViewById<RecyclerView>(R.id.rvBeautyDeals)
        val deals = listOf(
            BeautyDeal(R.drawable.revlon, "Upto\n10% OFF"),
            BeautyDeal(R.drawable.lakme, "Upto\n20% OFF"),
            BeautyDeal(R.drawable.garnier, "Upto\n15% OFF"),
            BeautyDeal(R.drawable.maybelline, "Upto\n5% OFF"),
            BeautyDeal(R.drawable.clinique, "Upto\n25% OFF"),
            BeautyDeal(R.drawable.sugar, "Upto\n60% OFF")
        )
        rvBeautyDeals.layoutManager = GridLayoutManager(this, 3)
        rvBeautyDeals.adapter = BeautyDealAdapter(deals)

        // 4. Bottom Navigation Icons
        val navHome = findViewById<ImageView>(R.id.navHome)
        val navGrid = findViewById<ImageView>(R.id.navGrid)
        val navCart = findViewById<FrameLayout>(R.id.navCart)
        val navFavorites = findViewById<ImageView>(R.id.navFavorites)
        val navProfile = findViewById<ImageView>(R.id.navProfile)

        navHome.setOnClickListener {
            Toast.makeText(this, "Accueil", Toast.LENGTH_SHORT).show()
            navHome.setColorFilter(Color.BLACK)
        }
        navGrid.setOnClickListener {
            Toast.makeText(this, "Catégories", Toast.LENGTH_SHORT).show()
        }
        navCart.setOnClickListener {
            Toast.makeText(this, "Panier / Shop", Toast.LENGTH_SHORT).show()
        }
        navFavorites.setOnClickListener {
            Toast.makeText(this, "Favoris (Heart)", Toast.LENGTH_SHORT).show()
        }
        navProfile.setOnClickListener {
            Toast.makeText(this, "Profil Utilisateur", Toast.LENGTH_SHORT).show()
        }
    }
}