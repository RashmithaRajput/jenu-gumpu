package com.example.jenugumpu

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.jenugumpu.database.AppDatabase
import kotlinx.coroutines.launch

class StockActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_stock)

        val tvTotal = findViewById<TextView>(R.id.tvTotal)
        val tvHarvests = findViewById<TextView>(R.id.tvHarvests)

        val db = AppDatabase.getDatabase(this)

        lifecycleScope.launch {

            val harvestList = db.harvestDao().getAllHarvests()

            var total = 0
            var displayText = ""

            for (harvest in harvestList) {

                displayText +=
                    "Location: ${harvest.location}\n" +
                            "Quantity: ${harvest.quantity} L\n" +
                            "Floral Source: ${harvest.floralSource}\n\n"

                total += harvest.quantity.toInt()
            }

            runOnUiThread {

                tvHarvests.text = displayText
                tvTotal.text = "Total Stock: $total L"
            }
        }
    }
}