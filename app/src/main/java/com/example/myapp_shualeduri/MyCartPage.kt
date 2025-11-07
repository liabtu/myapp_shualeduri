package com.example.myapp_shualeduri

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MyCartPage : AppCompatActivity() {

    private var quantity = 1
    private var price = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_my_cart_page)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val tvQuantity = findViewById<TextView>(R.id.tvQuantity)
        val tvTotalAmount = findViewById<TextView>(R.id.tvTotalAmount)
        val tvPrice = findViewById<TextView>(R.id.tvPrice)
        val buttonPlus = findViewById<Button>(R.id.button_plus)
        val buttonMinus = findViewById<Button>(R.id.button_minus)
        val arrowBack = findViewById<ImageView>(R.id.arrow)
        val placeOrderButton = findViewById<Button>(R.id.PlaceOrderButton)

        // ვიღებთ ფასს ProductPage-დან
        price = intent.getIntExtra("PRICE", 0)
        tvPrice.text = "$$price"
        tvTotalAmount.text = "$$price"

        // "+" ღილაკი
        buttonPlus.setOnClickListener {
            quantity++
            tvQuantity.text = quantity.toString()
            updateTotal(tvTotalAmount)
        }

        // "-" ღილაკი (1-ზე ქვემოთ არ ჩამოდის)
        buttonMinus.setOnClickListener {
            if (quantity > 1) {
                quantity--
                tvQuantity.text = quantity.toString()
                updateTotal(tvTotalAmount)
            }
        }

        // უკან დაბრუნება ProductPage-ზე
        arrowBack.setOnClickListener {
            finish()
        }

        // ღილაკი → SuccessfulyPop
        placeOrderButton.setOnClickListener {
            val intent = Intent(this, SuccessfulyPop::class.java)
            startActivity(intent)
        }
    }

    private fun updateTotal(tvTotalAmount: TextView) {
        val total = price * quantity
        tvTotalAmount.text = "$$total"
    }
}
