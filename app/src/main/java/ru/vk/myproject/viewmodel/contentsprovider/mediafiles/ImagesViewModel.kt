package ru.vk.myproject.viewmodel.contentsprovider.mediafiles

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class ImagesViewModel @Inject constructor(
    context: Application
) : AndroidViewModel(context) {
}