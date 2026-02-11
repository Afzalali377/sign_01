package com.masjidapp.service

import android.app.NotificationManager
import android.content.Context
import androidx.core.app.NotificationCompat
import com.google.firebase.messaging.FirebaseMessagingService
import com.google.firebase.messaging.RemoteMessage
import com.masjidapp.utils.NotificationHelper
import com.masjidapp.utils.VoiceHelper
import android.os.Handler
import android.os.Looper

class MyFirebaseMessagingService : FirebaseMessagingService() {

    override fun onMessageReceived(remoteMessage: RemoteMessage) {
        // Handle FCM messages here.
        // If the application is in the foreground handle both data and notification messages here.
        // Also if you intend on generating your own notifications as a result of a received FCM
        // message, here is where that should be initiated.

        val title = remoteMessage.notification?.title ?: "Masjid Announcement"
        val body = remoteMessage.notification?.body ?: "New message from Masjid"
        
        // 1. Show Notification
        val notificationHelper = NotificationHelper(applicationContext)
        notificationHelper.showNotification(title, body)

        // 2. Voice Announcement (if data payload says so or user settings allow)
        val shouldSpeak = remoteMessage.data["speak"] == "true"
        
        if (shouldSpeak) {
             Handler(Looper.getMainLooper()).post {
                val voiceHelper = VoiceHelper(applicationContext)
                Handler(Looper.getMainLooper()).postDelayed({
                    voiceHelper.speak(body)
                }, 1000)
            }
        }
    }

    override fun onNewToken(token: String) {
        // Send token to your backend server
        super.onNewToken(token)
    }
}
