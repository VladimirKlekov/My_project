package ru.vk.myproject.dto

import android.net.Uri

data class DownloadItem(
    val id: Long,
    val name: String,
    val size: Long,
    val mimeType: String?,
    val uri: Uri
)
