package com.masjidapp

import android.content.Context
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.TextView
import android.widget.SeekBar
import com.google.android.material.switchmaterial.SwitchMaterial
import com.masjidapp.utils.Scheduler

class SettingsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_settings)

        val switchNotifications = findViewById<SwitchMaterial>(R.id.switchNotifications)
        val switchVoice = findViewById<SwitchMaterial>(R.id.switchVoice)
        val seekBarTiming = findViewById<SeekBar>(R.id.seekBarTiming)
        val tvTiming = findViewById<TextView>(R.id.tvTiming)

        val prefs = getSharedPreferences("MasjidAppSettings", Context.MODE_PRIVATE)

        // Load Preferences
        switchNotifications.isChecked = prefs.getBoolean("notifications_enabled", true)
        switchVoice.isChecked = prefs.getBoolean("voice_enabled", true)
        val savedOffset = prefs.getInt("alert_offset", 0)
        seekBarTiming.progress = savedOffset
        updateTimingText(tvTiming, savedOffset)

        // Listeners
        switchNotifications.setOnCheckedChangeListener { _, isChecked ->
            prefs.edit().putBoolean("notifications_enabled", isChecked).apply()
        }

        switchVoice.setOnCheckedChangeListener { _, isChecked ->
            prefs.edit().putBoolean("voice_enabled", isChecked).apply()
        }

        seekBarTiming.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) {
                updateTimingText(tvTiming, progress)
            }

            override fun onStartTrackingTouch(seekBar: SeekBar?) {}

            override fun onStopTrackingTouch(seekBar: SeekBar?) {
                prefs.edit().putInt("alert_offset", seekBar?.progress ?: 0).apply()
                // TODO: Reschedule alarms with new offset
                // For MVP simplicity, we assume alarms are rescheduled on next app launch or refresh
                // But we should really do it here:
                rescheduleAlarms()
            }
        })
    }

    private fun updateTimingText(tv: TextView, minutes: Int) {
        if (minutes == 0) {
            tv.text = "On Time"
        } else {
            tv.text = "$minutes min before"
        }
    }

    private fun rescheduleAlarms() {
        // Trigger a reschedule logic - reusing the main logic
        // In a real app, inject the Repository to get the times.
        // Here we just notify the user (toast) or rely on the fact that Scheduler reads prefs at runtime?
        // Wait, Scheduler calculates the trigger time at *schedule* time. So we DO need to reschedule.
        
        // Simulating a reschedule for the demo
        val scheduler = Scheduler(this)
        // Re-scheduling hardcoded for demo purposes as we don't have a shared DB yet
         val namazList = listOf(
            Pair("Fajr", "05:12"),
            Pair("Zuhr", "13:30"),
            Pair("Asr", "17:00"),
            Pair("Maghrib", "18:45"),
            Pair("Isha", "20:30")
        )
        namazList.forEach { (name, time) ->
            val parts = time.split(":")
            scheduler.scheduleNamazAlert(name, parts[0].toInt(), parts[1].toInt())
        }
    }
}
