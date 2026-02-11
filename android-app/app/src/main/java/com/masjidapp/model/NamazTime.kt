package com.masjidapp.model

data class NamazTime(
    val name: String,
    val startTime: String, // Azaan time, e.g., "05:12"
    val iqamahTime: String, // Iqamah time, e.g., "05:45"
    val endTime: String, // End time, e.g., "06:30"
    var isNotificationEnabled: Boolean = true,
    var isVoiceEnabled: Boolean = true
)
