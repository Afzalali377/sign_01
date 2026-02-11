package com.masjidapp.utils

import android.content.Context
import androidx.work.Worker
import androidx.work.WorkerParameters
import android.os.Handler
import android.os.Looper

class NamazAlertWorker(
    context: Context,
    workerParams: WorkerParameters
) : Worker(context, workerParams) {

    override fun doWork(): Result {
        val namazName = inputData.getString("namaz_name") ?: return Result.failure()
        val namazTime = inputData.getString("namaz_time") ?: ""
        
        // Show Notification
        val notificationHelper = NotificationHelper(applicationContext)
        notificationHelper.showNotification(
            "🕌 $namazName Namaz",
            "Azaan ho chuki hai. Waqt: $namazTime"
        )

        // Voice Announcement (needs to run on main thread for TTS initialization usually, 
        // but TTS engine is separate. However, creating VoiceHelper inside Worker might be tricky 
        // if TTS takes time to init. For MVP, we'll try simple usage.)
        
        Handler(Looper.getMainLooper()).post {
            val voiceHelper = VoiceHelper(applicationContext)
            // Give TTS a moment to init
            Handler(Looper.getMainLooper()).postDelayed({
                voiceHelper.speak("Allahu Akbar... $namazName ki namaz ka waqt ho chuka hai")
            }, 1000)
        }

        return Result.success()
    }
}
