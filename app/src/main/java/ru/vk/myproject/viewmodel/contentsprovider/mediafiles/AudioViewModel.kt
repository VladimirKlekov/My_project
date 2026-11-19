package ru.vk.myproject.viewmodel.contentsprovider.mediafiles

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import ru.vk.myproject.dto.AudioFile
import ru.vk.myproject.repository.contentsprovider.mediafiles.AudioRepositoryImpl
import javax.inject.Inject

@HiltViewModel
class AudioViewModel @Inject constructor(
    context: Application
) : AndroidViewModel(context) {
    private val repository = AudioRepositoryImpl(context)

    suspend fun getAudioFiles(): List<AudioFile>{
        return  repository.getAudioFiles()
    }
}