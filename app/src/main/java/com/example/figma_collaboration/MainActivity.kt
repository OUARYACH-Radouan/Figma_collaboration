package com.example.figma_collaboration

import android.graphics.Color
import android.os.Bundle
import android.text.SpannableString
import android.text.Spanned
import android.text.style.ForegroundColorSpan
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.textview.MaterialTextView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.home_activity)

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



    }
}