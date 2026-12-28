package com.example.figma_collaboration

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.FrameLayout
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.annotation.LayoutRes
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.snackbar.Snackbar

/** Hosts a page layout above the shared HyperMart navigation bar. */
abstract class HyperMartActivity(@param:LayoutRes private val pageLayout: Int) : AppCompatActivity() {
    private val cart by lazy { getSharedPreferences("hypermart_cart", MODE_PRIVATE) }

    protected var chairQuantity: Int
        get() = cart.getInt("chair_quantity", 0)
        set(value) { cart.edit().putInt("chair_quantity", value).apply() }

    protected var washerQuantity: Int
        get() = cart.getInt("washer_quantity", 2)
        set(value) { cart.edit().putInt("washer_quantity", value).apply() }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_shell)
        layoutInflater.inflate(pageLayout, findViewById<FrameLayout>(R.id.screen_content), true)

        val shell = findViewById<View>(R.id.screen_shell)
        ViewCompat.setOnApplyWindowInsetsListener(shell) { view, insets ->
            val safe = insets.getInsets(
                WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout()
            )
            view.setPadding(safe.left, safe.top, safe.right, safe.bottom)
            insets
        }

        findViewById<View>(R.id.hm_nav_home).setOnClickListener {
            if (this !is MainActivity) {
                startActivity(Intent(this, MainActivity::class.java).addFlags(
                    Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
                ))
            }
        }
        findViewById<View>(R.id.hm_nav_favorites).setOnClickListener {
            if (this !is HomeActivity) {
                startActivity(Intent(this, HomeActivity::class.java).addFlags(
                    Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
                ))
            }
        }
        findViewById<View>(R.id.hm_cart).setOnClickListener { openCart() }
        for ((button, label) in listOf(
            R.id.hm_nav_categories to R.string.hm_categories,
            R.id.hm_nav_profile to R.string.hm_profile
        )) {
            findViewById<View>(button).setOnClickListener {
                Snackbar.make(shell, label, Snackbar.LENGTH_SHORT)
                    .setAnchorView(R.id.hm_nav_bar).show()
            }
        }
    }

    protected open fun openCart() {
        startActivity(Intent(this, PageThreeActivity::class.java).addFlags(
            Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
        ))
    }

    override fun onResume() {
        super.onResume()
        updateCartBadge()
    }

    protected fun updateCartBadge() {
        val total = chairQuantity + washerQuantity
        findViewById<TextView>(R.id.hm_cart_count).text = if (total > 99) "99+" else total.toString()
    }
}
