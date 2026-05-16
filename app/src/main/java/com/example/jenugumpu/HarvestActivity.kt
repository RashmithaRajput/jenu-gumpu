package com.example.jenugumpu

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.jenugumpu.database.AppDatabase
import com.example.jenugumpu.database.Harvest
import kotlinx.coroutines.launch

class HarvestActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_harvest)

        val location = findViewById<EditText>(R.id.etLocation)
        val quantity = findViewById<EditText>(R.id.etQuantity)
        val floral = findViewById<EditText>(R.id.etFloral)
        val saveButton = findViewById<Button>(R.id.btnSave)

        val db = AppDatabase.getDatabase(this)

        saveButton.setOnClickListener {

            val locText = location.text.toString()
            val qtyText = quantity.text.toString()
            val floralText = floral.text.toString()

            val harvest = Harvest(
                location = locText,
                quantity = qtyText,
                floralSource = floralText
            )

            lifecycleScope.launch {

                db.harvestDao().insertHarvest(harvest)

                runOnUiThread {

                    Toast.makeText(
                        this@HarvestActivity,
                        "Harvest Saved to Database",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
        }
    }
}