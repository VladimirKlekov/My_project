package ru.vk.myproject.dto

import android.net.Uri

data class MediaImage(
    val id: Long,
    val uri: Uri,
    val name: String,
    val size: Long,
    val dateAdded: Long
)