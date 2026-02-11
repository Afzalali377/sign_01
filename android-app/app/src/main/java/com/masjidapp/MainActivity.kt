package com.masjidapp

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.TextView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.graphics.Color
import com.masjidapp.model.NamazTime
import com.masjidapp.utils.Scheduler
import java.util.Calendar

import android.widget.Button
import android.content.Intent
import com.masjidapp.ramzan.RamzanActivity
import com.masjidapp.ramzan.ZakatCalculatorActivity

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: NamazAdapter
    private val namazList = mutableListOf<NamazTime>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Buttons
        findViewById<Button>(R.id.btnRamzan).setOnClickListener {
            startActivity(Intent(this, RamzanActivity::class.java))
        }
        findViewById<Button>(R.id.btnZakat).setOnClickListener {
            startActivity(Intent(this, ZakatCalculatorActivity::class.java))
        }
        findViewById<Button>(R.id.btnSettings).setOnClickListener {
            startActivity(Intent(this, SettingsActivity::class.java))
        }

        // Dummy Data - In real app, fetch from Firebase/Admin
        namazList.add(NamazTime("Fajr", "05:12", "05:45", "06:30"))
        namazList.add(NamazTime("Zuhr", "13:30", "14:00", "16:45"))
        namazList.add(NamazTime("Asr", "17:00", "17:15", "18:40"))
        namazList.add(NamazTime("Maghrib", "18:45", "18:50", "20:00"))
        namazList.add(NamazTime("Isha", "20:30", "20:45", "04:30"))

        recyclerView = findViewById(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)
        adapter = NamazAdapter(namazList)
        recyclerView.adapter = adapter

        // Schedule Alerts
        val scheduler = Scheduler(this)
        namazList.forEach { namaz ->
            val parts = namaz.startTime.split(":")
            if (parts.size == 2) {
                scheduler.scheduleNamazAlert(namaz.name, parts[0].toInt(), parts[1].toInt())
            }
        }
    }

    inner class NamazAdapter(private val list: List<NamazTime>) :
        RecyclerView.Adapter<NamazAdapter.ViewHolder>() {

        inner class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
            val name: TextView = itemView.findViewById(R.id.tvName)
            val time: TextView = itemView.findViewById(R.id.tvTime)
            val range: TextView = itemView.findViewById(R.id.tvRange)
            val container: View = itemView.findViewById(R.id.container)
        }

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
            val view = LayoutInflater.from(parent.context)
                .inflate(R.layout.item_namaz, parent, false)
            return ViewHolder(view)
        }

        override fun onBindViewHolder(holder: ViewHolder, position: Int) {
            val item = list[position]
            holder.name.text = item.name
            holder.time.text = "Azaan: ${item.startTime} | Iqamah: ${item.iqamahTime}"
            holder.range.text = "${item.startTime} - ${item.endTime}"

            // Highlight Logic (Simple check based on current hour for demo)
            // In real app, compare minutes properly
            if (isCurrentNamaz(item)) {
                holder.container.setBackgroundColor(Color.parseColor("#E8F5E9")) // Greenish
            } else {
                holder.container.setBackgroundColor(Color.WHITE)
            }
        }

        override fun getItemCount() = list.size

        private fun isCurrentNamaz(item: NamazTime): Boolean {
             // Placeholder logic for highlighting
             // TODO: Implement exact time comparison
             return false 
        }
    }
}
