package com.example.figma_collaboration

import android.graphics.Color
import android.os.Bundle
import android.text.SpannableString
import android.text.Spanned
import android.text.style.ForegroundColorSpan
import com.google.android.material.button.MaterialButton
import com.google.android.material.textview.MaterialTextView

class MainActivity : HyperMartActivity(R.layout.home_activity) {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val logo = findViewById<MaterialTextView>(R.id.tvLogo)
        val txtlogo = SpannableString("HyperMart")

        txtlogo.setSpan(
            ForegroundColorSpan(Color.parseColor("#FDAA5D")),
            0,5,
            Spanned.SPAN_EXCLUSIVE_EXCLUSIVE
        )

        txtlogo.setSpan(
            ForegroundColorSpan(Color.parseColor("#2EACAA")),
            5,9,
            Spanned.SPAN_EXCLUSIVE_EXCLUSIVE
        )

        logo.text = txtlogo

        findViewById<MaterialButton>(R.id.btnCart).setOnClickListener {
            openCart()
        }

    }
}