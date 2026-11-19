package ru.vk.myproject.interfeses.contentsprovider.mediafiles

import ru.vk.myproject.dto.RawPhoto

interface ImagesRepository {
    suspend fun loadImagesFromMediaStore(): List<RawPhoto>
}