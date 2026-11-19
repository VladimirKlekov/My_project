package ru.vk.myproject.viewmodel.contentsprovider.mediafiles

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import ru.vk.myproject.dto.groupPhotosByDate
import ru.vk.myproject.interfeses.contentsprovider.mediafiles.GalleryItemPhoto
import ru.vk.myproject.repository.contentsprovider.mediafiles.ImagesRepositoryImpl
import javax.inject.Inject

@HiltViewModel
class ImagesViewModel @Inject constructor(
    context: Application
) : AndroidViewModel(context) {
    private val repository = ImagesRepositoryImpl(context)

    private val _galleryItems = MutableStateFlow<List<GalleryItemPhoto>>(emptyList())
    val galleryItems: StateFlow<List<GalleryItemPhoto>> = _galleryItems.asStateFlow()

    fun loadGallery() {
        viewModelScope.launch {

            val rawPhotos = repository.loadImagesFromMediaStore()


            val groupedList = withContext(Dispatchers.Default) {
                groupPhotosByDate(rawPhotos)
            }
            _galleryItems.value = groupedList
        }
    }
}
