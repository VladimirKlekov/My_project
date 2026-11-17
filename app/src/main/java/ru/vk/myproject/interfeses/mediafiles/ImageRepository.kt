package ru.vk.myproject.interfeses.mediafiles

import ru.vk.myproject.dto.MediaImage
import ru.vk.myproject.dto.RawPhoto

interface ImageRepository {
    suspend fun loadImagesFromMediaStore(): List<RawPhoto>
}