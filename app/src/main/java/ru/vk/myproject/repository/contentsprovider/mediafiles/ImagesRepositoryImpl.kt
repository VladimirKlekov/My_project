package ru.vk.myproject.repository.contentsprovider.mediafiles

import android.content.ContentUris
import android.content.Context
import android.provider.MediaStore
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import ru.vk.myproject.dto.RawPhoto
import ru.vk.myproject.interfeses.contentsprovider.mediafiles.ImagesRepository
import javax.inject.Singleton

@Singleton
class ImagesRepositoryImpl(private val context: Context): ImagesRepository {

    override suspend fun loadImagesFromMediaStore(): List<RawPhoto> = withContext(Dispatchers.IO) {
        val photos = mutableListOf<RawPhoto>()
        val collection = MediaStore.Images.Media.EXTERNAL_CONTENT_URI
        val projection = arrayOf(
            MediaStore.Images.Media._ID,
            MediaStore.Images.Media.DATE_ADDED,
            MediaStore.Images.Media.DATE_TAKEN
        )
        val sortOrder = "${MediaStore.Images.Media.DATE_ADDED} DESC"

        context.contentResolver.query(
            collection, projection, null, null, sortOrder
        )?.use { cursor ->
            val idCol = cursor.getColumnIndexOrThrow(MediaStore.Images.Media._ID)
            val addedCol = cursor.getColumnIndexOrThrow(MediaStore.Images.Media.DATE_ADDED)
            val takenCol = cursor.getColumnIndexOrThrow(MediaStore.Images.Media.DATE_TAKEN)

            while (cursor.moveToNext()) {
                val id = cursor.getLong(idCol)
                val addedSec = cursor.getLong(addedCol)
                val takenMillis = cursor.getLong(takenCol)
                val finalSec = if (takenMillis > 0) takenMillis / 1000L else addedSec

                val uri = ContentUris.withAppendedId(collection, id)
                photos.add(RawPhoto(id, uri, finalSec))
            }
        }
        return@withContext photos
    }
}