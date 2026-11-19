package ru.vk.myproject.dto

import android.net.Uri

data class AudioItem(
    val id: Long,
    val title: String,
    val artist: String,
    val duration: Long,
    val uri: Uri,
    var isPlaying: Boolean = false
)