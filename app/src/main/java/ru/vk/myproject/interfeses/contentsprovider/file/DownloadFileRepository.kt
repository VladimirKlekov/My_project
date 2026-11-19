package ru.vk.myproject.interfeses.contentsprovider.file

import ru.vk.myproject.dto.DownloadItem

interface DownloadFileRepository {

    fun getDownloads(): List<DownloadItem>
}