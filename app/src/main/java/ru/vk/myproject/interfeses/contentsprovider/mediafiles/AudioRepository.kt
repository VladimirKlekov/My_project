package ru.vk.myproject.interfeses.contentsprovider.mediafiles

import ru.vk.myproject.dto.AudioFile

interface AudioRepository {

    suspend fun getAudioFiles(): List<AudioFile>
}