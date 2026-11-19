package ru.vk.myproject.viewmodel.contentsprovider.file

import android.app.Application
import android.os.Build
import androidx.annotation.RequiresApi
import androidx.lifecycle.AndroidViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import ru.vk.myproject.dto.DownloadItem
import ru.vk.myproject.repository.contentsprovider.file.DownloadFileRepositoryImpl
import javax.inject.Inject

@HiltViewModel
class DownloadFileViewModel @Inject constructor(
    context: Application
) : AndroidViewModel(context) {
    private val repository = DownloadFileRepositoryImpl(context)


    suspend fun getDownloads(): List<DownloadItem> {
        return repository.getDownloads()
    }
}