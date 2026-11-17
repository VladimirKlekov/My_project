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
import ru.vk.myproject.dto.MediaImage
import ru.vk.myproject.dto.RawPhoto
import ru.vk.myproject.dto.groupPhotosByDate
import ru.vk.myproject.interfeses.mediafiles.GalleryItem
import ru.vk.myproject.repository.contentsprovider.mediafiles.ImageRepositoryImpl
import javax.inject.Inject

@HiltViewModel
class ImagesViewModel @Inject constructor(
    context: Application
) : AndroidViewModel(context) {
    private val repository = ImageRepositoryImpl(context)

    private val _galleryItems = MutableStateFlow<List<GalleryItem>>(emptyList())
    val galleryItems: StateFlow<List<GalleryItem>> = _galleryItems.asStateFlow()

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
