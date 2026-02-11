package com.masjidapp.ramzan

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import com.masjidapp.R

class ZakatCalculatorActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_zakat)

        val etGold = findViewById<EditText>(R.id.etGold) // in grams
        val etSilver = findViewById<EditText>(R.id.etSilver) // in grams
        val etCash = findViewById<EditText>(R.id.etCash)
        val etBusiness = findViewById<EditText>(R.id.etBusiness)
        val btnCalculate = findViewById<Button>(R.id.btnCalculate)
        val tvResult = findViewById<TextView>(R.id.tvResult)

        // Mock Rates (Should be fetched live)
        val goldRatePerGram = 15000.0 // Example
        val silverRatePerGram = 200.0 // Example
        val nisabGold = 87.48 // grams
        val nisabSilver = 612.36 // grams

        btnCalculate.setOnClickListener {
            val goldGrams = etGold.text.toString().toDoubleOrNull() ?: 0.0
            val silverGrams = etSilver.text.toString().toDoubleOrNull() ?: 0.0
            val cash = etCash.text.toString().toDoubleOrNull() ?: 0.0
            val business = etBusiness.text.toString().toDoubleOrNull() ?: 0.0

            val totalAssets = (goldGrams * goldRatePerGram) + (silverGrams * silverRatePerGram) + cash + business
            
            // Simplified Nisab check (using Silver as safer baseline for caution)
            val nisabThreshold = nisabSilver * silverRatePerGram
            
            if (totalAssets >= nisabThreshold) {
                val zakat = totalAssets * 0.025
                tvResult.text = "Mashallah! You are Sahib-e-Nisab.\n\nTotal Assets: ${String.format("%.2f", totalAssets)}\nZakat Payable (2.5%): ${String.format("%.2f", zakat)}"
                tvResult.setTextColor(resources.getColor(android.R.color.holo_green_dark))
            } else {
                 tvResult.text = "Total Assets: ${String.format("%.2f", totalAssets)}\n\nYou are below the Nisab threshold (${String.format("%.2f", nisabThreshold)}).\nZakat is not obligatory."
                 tvResult.setTextColor(resources.getColor(android.R.color.darker_gray))
            }
        }
    }
}
