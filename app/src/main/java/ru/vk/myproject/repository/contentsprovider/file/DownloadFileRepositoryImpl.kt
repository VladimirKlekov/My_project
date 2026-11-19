package ru.vk.myproject.repository.contentsprovider.file

import android.content.ContentUris
import android.content.Context
import android.os.Build
import android.os.Environment
import android.provider.MediaStore
import android.webkit.MimeTypeMap
import androidx.annotation.RequiresApi
import androidx.core.net.toUri
import ru.vk.myproject.dto.DownloadItem
import ru.vk.myproject.interfeses.contentsprovider.file.DownloadFileRepository

class DownloadFileRepositoryImpl(private val context: Context) : DownloadFileRepository {

    override fun getDownloads(): List<DownloadItem> {
        val downloadsList = mutableListOf<DownloadItem>()

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            // Android 10 (API 29) и выше — используется MediaStore.Downloads
            val collection = MediaStore.Downloads.getContentUri(MediaStore.VOLUME_EXTERNAL)

            val projection = arrayOf(
                MediaStore.Downloads._ID,
                MediaStore.Downloads.DISPLAY_NAME,
                MediaStore.Downloads.SIZE,
                MediaStore.Downloads.MIME_TYPE
            )

            val sortOrder = "${MediaStore.Downloads.DATE_ADDED} DESC"

            context.contentResolver.query(
                collection,
                projection,
                null,
                null,
                sortOrder
            )?.use { cursor ->
                val idColumn = cursor.getColumnIndexOrThrow(MediaStore.Downloads._ID)
                val nameColumn = cursor.getColumnIndexOrThrow(MediaStore.Downloads.DISPLAY_NAME)
                val sizeColumn = cursor.getColumnIndexOrThrow(MediaStore.Downloads.SIZE)
                val mimeColumn = cursor.getColumnIndexOrThrow(MediaStore.Downloads.MIME_TYPE)

                while (cursor.moveToNext()) {
                    val id = cursor.getLong(idColumn)
                    val name = cursor.getString(nameColumn)
                    val size = cursor.getLong(sizeColumn)
                    val mimeType = cursor.getString(mimeColumn) ?: "application/octet-stream"
                    val contentUri = ContentUris.withAppendedId(collection, id)

                    downloadsList.add(DownloadItem(id, name, size, mimeType, contentUri))
                }
            }
        } else {
            // Android 9 (API 28) и ниже — читаем папку напрямую через File
            @Suppress("DEPRECATION")
            val downloadsDir = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS)

            // сщртировка от новых к старым
            val files = downloadsDir.listFiles()
                ?.filter { it.isFile }
                ?.sortedByDescending { it.lastModified() }
                .orEmpty()

            files.forEachIndexed { index, file ->
                val extension = file.extension.lowercase()
                val mimeType = MimeTypeMap.getSingleton().getMimeTypeFromExtension(extension)
                    ?: "application/octet-stream"

                downloadsList.add(
                    DownloadItem(
                        id = index.toLong(), // У обычных файлов нет ID из MediaStore, генерируем порядковый
                        name = file.name,
                        size = file.length(),
                        mimeType = mimeType,
                        uri = file.toUri() // Проверьте, как называется это поле в вашем DownloadItem
                    )
                )
            }
        }

        return downloadsList
    }


}