package com.masjidapp.utils

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.util.Log
import com.masjidapp.model.NamazTime

class BootReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action == Intent.ACTION_BOOT_COMPLETED) {
            Log.d("BootReceiver", "Device booted, rescheduling alarms...")
            
            // In a real app, we would fetch saved Namaz times from a local database (Room) or SharedPreferences.
            // For this MVP, we will re-schedule hardcoded/default times or saved times if we had a proper repository.
            
            // Example of triggering the scheduler again
            val scheduler = Scheduler(context)
            
            // Mock Data - ideally should come from a Repository
            val namazList = listOf(
                NamazTime("Fajr", "05:12", "05:45", "06:30"),
                NamazTime("Zuhr", "13:30", "14:00", "16:45"),
                NamazTime("Asr", "17:00", "17:15", "18:40"),
                NamazTime("Maghrib", "18:45", "18:50", "20:00"),
                NamazTime("Isha", "20:30", "20:45", "04:30")
            )

            namazList.forEach { namaz ->
                val parts = namaz.startTime.split(":")
                if (parts.size == 2) {
                    scheduler.scheduleNamazAlert(namaz.name, parts[0].toInt(), parts[1].toInt())
                }
            }
        }
    }
}
