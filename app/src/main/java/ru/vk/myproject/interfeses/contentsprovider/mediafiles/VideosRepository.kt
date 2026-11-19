package ru.vk.myproject.interfeses.contentsprovider.mediafiles

import ru.vk.myproject.dto.RawVideo

interface VideosRepository {
    suspend fun getVideos(): List<RawVideo>
}