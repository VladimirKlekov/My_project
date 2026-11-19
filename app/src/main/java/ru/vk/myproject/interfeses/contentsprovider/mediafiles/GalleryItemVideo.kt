package ru.vk.myproject.interfeses.contentsprovider.mediafiles

import android.net.Uri

sealed interface GalleryItemVideo {
    val id: String

    data class DateHeader(
        val dateTitle: String
    ) : GalleryItemVideo {
        override val id: String = "header_$dateTitle"
    }

    data class VideoItem(
        val videoId: Long,
        val uri: Uri,
        val duration: Int,
        val name: String,
        val dataAdded: Long
    ) : GalleryItemVideo {
        override val id: String = "video_$videoId"
    }
}