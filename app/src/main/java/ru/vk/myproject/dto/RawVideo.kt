package ru.vk.myproject.dto

import android.net.Uri
import ru.vk.myproject.interfeses.mediafiles.GalleryItemPhoto
import ru.vk.myproject.interfeses.mediafiles.GalleryItemVideo
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

data class RawVideo(
    val id: Long,
    val contentUri: Uri,
    val name: String,
    val duration: Int,
    val dateAddedSeconds: Long
)

fun groupVideosByDate(video: List<RawVideo>): List<GalleryItemVideo> {
    val dateFormat = SimpleDateFormat("d MMMM yyyy", Locale("ru"))

    return video
        // В MediaStore дата часто хранится в секундах, переводим в миллисекунды и сортируем (новые сверху)
        .sortedByDescending { it.dateAddedSeconds }
        .groupBy { video ->
            dateFormat.format(Date(video.dateAddedSeconds * 1000L))
        }
        .flatMap { (dateString, photosInDay) ->
            val header = GalleryItemVideo.DateHeader(dateString)
            val items = photosInDay.map {
                GalleryItemVideo.VideoItem(
                    it.id,
                    it.contentUri,
                    it.duration,
                    it.name,
                    it.dateAddedSeconds * 1000L
                )
            }
            listOf(header) + items
        }
}

