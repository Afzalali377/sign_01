package com.masjidapp.utils

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.util.Log
import android.os.Handler
import android.os.Looper

class AlarmReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent) {
        val namazName = intent.getStringExtra("namaz_name") ?: return
        val namazTime = intent.getStringExtra("namaz_time") ?: ""

        Log.d("AlarmReceiver", "Alarm triggered for $namazName at $namazTime")

        // Check User Preferences
        val prefs = context.getSharedPreferences("MasjidAppSettings", Context.MODE_PRIVATE)
        val isNotifEnabled = prefs.getBoolean("notifications_enabled", true)
        val isVoiceEnabled = prefs.getBoolean("voice_enabled", true)
        // Check if this specific namaz is enabled (default true)
        val isSpecificNamazEnabled = prefs.getBoolean("namaz_${namazName}_enabled", true)

        if (!isSpecificNamazEnabled) return

        if (isNotifEnabled) {
            val notificationHelper = NotificationHelper(context)
            notificationHelper.showNotification(
                "🕌 $namazName Namaz",
                "Time for $namazName ($namazTime)"
            )
        }

        if (isVoiceEnabled) {
            // Voice needs to be handled carefully in a Receiver. 
            // Receivers are short-lived. Starting a service or using a singleton Helper might be better.
            // For MVP, we'll try a quick handler, but in production, use a Foreground Service.
            Handler(Looper.getMainLooper()).post {
                val voiceHelper = VoiceHelper(context)
                // Small delay to ensure init
                Handler(Looper.getMainLooper()).postDelayed({
                    voiceHelper.speak("Allahu Akbar... $namazName ki namaz ka waqt ho chuka hai")
                }, 1000)
            }
        }
    }
}
