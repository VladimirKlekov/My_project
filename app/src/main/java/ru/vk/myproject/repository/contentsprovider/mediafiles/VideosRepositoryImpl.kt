package ru.vk.myproject.repository.contentsprovider.mediafiles

import android.content.ContentUris
import android.content.Context
import android.net.Uri
import android.provider.MediaStore
import ru.vk.myproject.dto.RawVideo
import ru.vk.myproject.interfeses.contentsprovider.mediafiles.VideosRepository
import javax.inject.Singleton

@Singleton
class VideosRepositoryImpl(private val context: Context) : VideosRepository {

    override suspend fun getVideos(): List<RawVideo> {

        val videoList = mutableListOf<RawVideo>()

        val collection = MediaStore.Video.Media.EXTERNAL_CONTENT_URI

        val projection = arrayOf(
            MediaStore.Video.Media._ID,
            MediaStore.Video.Media.DISPLAY_NAME,
            MediaStore.Video.Media.DURATION,
            MediaStore.Video.Media.DATE_ADDED
        )

        val sortOrder = "${MediaStore.Video.Media.DATE_ADDED} DESC"

        context.contentResolver.query(
            collection,
            projection,
            null,
            null,
            sortOrder
        )?.use { cursor ->
            val idColumn = cursor.getColumnIndexOrThrow(MediaStore.Video.Media._ID)
            val nameColumn = cursor.getColumnIndexOrThrow(MediaStore.Video.Media.DISPLAY_NAME)
            val durationColumn = cursor.getColumnIndexOrThrow(MediaStore.Video.Media.DURATION)
            val dateAddedColumn = cursor.getColumnIndexOrThrow(MediaStore.Video.Media.DATE_ADDED)

            while (cursor.moveToNext()) {
                val id = cursor.getLong(idColumn)
                val name = cursor.getString(nameColumn) ?: "Без названия"
                val duration = cursor.getInt(durationColumn)
                val dateAdded = cursor.getLong(dateAddedColumn)
                //  URI для доступа к конкретному файлу
                val contentUri: Uri = ContentUris.withAppendedId(collection, id)

                videoList.add(RawVideo(id, contentUri, name, duration, dateAdded))
            }
        }
        return videoList
    }

}