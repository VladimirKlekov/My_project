package ru.vk.myproject.interfeses.contentsprovider.mediafiles

import android.net.Uri

sealed interface GalleryItemPhoto {
    val id: String

    data class DateHeader(
        val dateTitle: String
    ) : GalleryItemPhoto {
        override val id: String = "header_$dateTitle"
    }

    data class PhotoItem(
        val photoId: Long,
        val uri: Uri,
        val dateTakenMillis: Long
    ) : GalleryItemPhoto {
        override val id: String = "photo_$photoId"
    }
}