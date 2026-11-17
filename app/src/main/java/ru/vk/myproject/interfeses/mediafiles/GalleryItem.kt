package ru.vk.myproject.interfeses.mediafiles

import android.net.Uri

sealed interface GalleryItem {
    val id: String

    data class DateHeader(
        val dateTitle: String
    ) : GalleryItem {
        override val id: String = "header_$dateTitle"
    }

    data class PhotoItem(
        val photoId: Long,
        val uri: Uri,
        val dateTakenMillis: Long
    ) : GalleryItem {
        override val id: String = "photo_$photoId"
    }
}