package com.example.jenugumpu

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val translateButton = findViewById<Button>(R.id.btnTranslate)

        val harvestButton = findViewById<Button>(R.id.btnHarvest)

        harvestButton.setOnClickListener {
            val intent = Intent(this, HarvestActivity::class.java)
            startActivity(intent)
        }

        val stockButton = findViewById<Button>(R.id.btnStock)

        stockButton.setOnClickListener {
            val intent = Intent(this, StockActivity::class.java)
            startActivity(intent)
        }

        val profitButton = findViewById<Button>(R.id.btnProfit)

        profitButton.setOnClickListener {
            val intent = Intent(this, ProfitActivity::class.java)
            startActivity(intent)
        }

        val gradesButton = findViewById<Button>(R.id.btnGrades)

        gradesButton.setOnClickListener {
            val intent = Intent(this, GradesActivity::class.java)
            startActivity(intent)
        }

        val aiButton = findViewById<Button>(R.id.btnAI)

        aiButton.setOnClickListener {
            val intent = Intent(this, TipsActivity::class.java)
            startActivity(intent)
        }
        translateButton.setOnClickListener {

            harvestButton.text = "ಜೇನು ಸೇರಿಸಿ"

            stockButton.text = "ಒಟ್ಟು ಜೇನು ಸಂಗ್ರಹ"

            profitButton.text = "ಲಾಭ ಲೆಕ್ಕಾಚಾರ"

            gradesButton.text = "ಜೇನು ಗುಣಮಟ್ಟ"

            aiButton.text = "AI ಮಾರಾಟ ಸಲಹೆಗಳು"

            translateButton.text = "ಕನ್ನಡಕ್ಕೆ ಅನುವಾದಿಸಲಾಗಿದೆ"
        }
    }
}
