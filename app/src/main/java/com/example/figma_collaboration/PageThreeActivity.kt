package com.example.figma_collaboration

import android.os.Bundle
import android.view.View
import android.widget.ImageButton
import android.widget.TextView
import com.google.android.material.button.MaterialButton
import com.google.android.material.snackbar.Snackbar

class PageThreeActivity : HyperMartActivity(R.layout.activity_page_three) {
    private var chairFavorite = true
    private var washerFavorite = true
    private lateinit var washerCards: List<View>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        findViewById<View>(R.id.screen_shell).setBackgroundResource(R.color.hm_surface)
        washerCards = listOf(
            findViewById(R.id.hm_washer_card),
            findViewById(R.id.hm_washer_card_copy)
        )

        chairFavorite = savedInstanceState?.getBoolean("chair_favorite") ?: true
        washerFavorite = savedInstanceState?.getBoolean("washer_favorite") ?: true

        findViewById<MaterialButton>(R.id.hm_add_chair).setOnClickListener {
            if (chairQuantity < 99) chairQuantity++
            refreshCart()
            showMessage("Chair added to cart")
        }
        for (card in washerCards) {
            card.findViewById<MaterialButton>(R.id.hm_washer_minus).setOnClickListener {
                if (washerQuantity > 0) washerQuantity--
                refreshCart()
            }
            card.findViewById<MaterialButton>(R.id.hm_washer_plus).setOnClickListener {
                if (washerQuantity < 99) washerQuantity++
                refreshCart()
            }
            card.findViewById<ImageButton>(R.id.hm_fav_washer).setOnClickListener {
                washerFavorite = !washerFavorite
                refreshFavorites()
            }
        }

        findViewById<ImageButton>(R.id.hm_fav_chair).setOnClickListener {
            chairFavorite = !chairFavorite
            refreshFavorites()
        }
        findViewById<ImageButton>(R.id.hm_show_brands).setOnClickListener {
            findViewById<android.widget.HorizontalScrollView>(R.id.hm_brand_scroll)
                .smoothScrollTo(Int.MAX_VALUE, 0)
        }
        findViewById<ImageButton>(R.id.hm_show_deals).setOnClickListener { showMessage("Beauty deals") }

        refreshCart()
        refreshFavorites()
    }

    override fun openCart() {
        showMessage("Cart: ${chairQuantity + washerQuantity} items")
    }

    private fun refreshCart() {
        val quantity = washerQuantity.toString()
        for (card in washerCards) {
            card.findViewById<TextView>(R.id.hm_washer_quantity).text = quantity
            card.findViewById<MaterialButton>(R.id.hm_washer_minus).isEnabled = washerQuantity > 0
            card.findViewById<MaterialButton>(R.id.hm_washer_plus).isEnabled = washerQuantity < 99
        }
        updateCartBadge()
        findViewById<MaterialButton>(R.id.hm_add_chair).isEnabled = chairQuantity < 99
    }

    private fun refreshFavorites() {
        findViewById<ImageButton>(R.id.hm_fav_chair).setImageResource(
            if (chairFavorite) R.drawable.hm_ic_favorite else R.drawable.hm_ic_heart
        )
        val washerIcon = if (washerFavorite) R.drawable.hm_ic_favorite else R.drawable.hm_ic_heart
        for (card in washerCards) {
            card.findViewById<ImageButton>(R.id.hm_fav_washer).setImageResource(washerIcon)
        }
    }

    private fun showMessage(message: String) {
        Snackbar.make(findViewById(R.id.hm_root), message, Snackbar.LENGTH_SHORT).show()
    }

    override fun onSaveInstanceState(outState: Bundle) {
        outState.putBoolean("chair_favorite", chairFavorite)
        outState.putBoolean("washer_favorite", washerFavorite)
        super.onSaveInstanceState(outState)
    }
}
