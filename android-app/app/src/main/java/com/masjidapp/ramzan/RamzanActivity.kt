package com.masjidapp.ramzan

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.TextView
import android.widget.CheckBox
import android.widget.LinearLayout
import android.widget.ProgressBar
import com.masjidapp.R
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class RamzanActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_ramzan)

        // Mock Data for Today (Ideally from Admin Panel/Firebase)
        val todayRoza = 12
        val sehriTime = "05:12 AM"
        val iftarTime = "06:45 PM"
        val dailyDua = "Allahumma laka sumtu wa bika aamantu wa 'ala rizqika aftartu."
        val dailyHadith = "The smell of the mouth of a fasting person is more pleasant to Allah than the smell of musk."

        // UI Binding
        findViewById<TextView>(R.id.tvRozaNumber).text = "Roza #$todayRoza"
        findViewById<TextView>(R.id.tvDate).text = SimpleDateFormat("EEEE, dd MMMM yyyy", Locale.getDefault()).format(Date())
        
        findViewById<TextView>(R.id.tvSehriTime).text = sehriTime
        findViewById<TextView>(R.id.tvIftarTime).text = iftarTime
        
        findViewById<TextView>(R.id.tvDailyDua).text = dailyDua
        findViewById<TextView>(R.id.tvDailyHadith).text = dailyHadith

        // Ibadat Checklist Logic
        setupChecklist()
    }

    private fun setupChecklist() {
        val tasks = listOf(
            "Fajr Prayer", "Quran Tilawat (1 Para)", "Zikr & Durood", 
            "Zuhr Prayer", "Asr Prayer", "Iftar Dua", 
            "Maghrib Prayer", "Isha & Taraweeh", "Tahajjud"
        )
        
        val container = findViewById<LinearLayout>(R.id.checklistContainer)
        val progressBar = findViewById<ProgressBar>(R.id.progressIbadat)
        val tvProgress = findViewById<TextView>(R.id.tvProgress)
        
        var completedCount = 0
        progressBar.max = tasks.size
        
        tasks.forEach { task ->
            val checkBox = CheckBox(this)
            checkBox.text = task
            checkBox.textSize = 16f
            checkBox.setOnCheckedChangeListener { _, isChecked ->
                if (isChecked) completedCount++ else completedCount--
                progressBar.progress = completedCount
                val percent = (completedCount * 100) / tasks.size
                tvProgress.text = "$percent% Completed"
            }
            container.addView(checkBox)
        }
    }
}
