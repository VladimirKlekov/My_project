package ru.vk.myproject.dto

import android.net.Uri
import ru.vk.myproject.interfeses.contentsprovider.mediafiles.GalleryItemPhoto
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

data class RawPhoto(val id: Long, val uri: Uri, val dateAddedSeconds: Long)

fun groupPhotosByDate(photos: List<RawPhoto>): List<GalleryItemPhoto> {
    val dateFormat = SimpleDateFormat("d MMMM yyyy", Locale("ru"))

    return photos
        // В MediaStore дата часто хранится в секундах, переводим в миллисекунды и сортируем (новые сверху)
        .sortedByDescending { it.dateAddedSeconds }
        .groupBy { photo ->
            dateFormat.format(Date(photo.dateAddedSeconds * 1000L))
        }
        .flatMap { (dateString, photosInDay) ->
            val header = GalleryItemPhoto.DateHeader(dateString)
            val items = photosInDay.map {
                GalleryItemPhoto.PhotoItem(it.id, it.uri, it.dateAddedSeconds * 1000L)
            }
            listOf(header) + items
        }
}

