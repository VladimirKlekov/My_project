package ru.vk.myproject.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class ContentProviderMenuViewModel  @Inject constructor(
    context: Application
) : AndroidViewModel(context){
}