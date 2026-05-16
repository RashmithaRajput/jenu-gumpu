package com.example.jenugumpu

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ProfitActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profit)

        val etPrice = findViewById<EditText>(R.id.etPrice)
        val etCost = findViewById<EditText>(R.id.etCost)
        val etQuantity = findViewById<EditText>(R.id.etCalcQuantity)
        val btnCalculate = findViewById<Button>(R.id.btnCalculate)
        val tvResult = findViewById<TextView>(R.id.tvResult)

        btnCalculate.setOnClickListener {

            val price = etPrice.text.toString().toInt()
            val cost = etCost.text.toString().toInt()
            val quantity = etQuantity.text.toString().toInt()

            val profit = (price * quantity) - cost

            tvResult.text = "Estimated Profit: ₹$profit"
        }
    }
}