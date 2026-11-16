package ru.vk.myproject.viewmodel

import android.app.Application
import android.graphics.Bitmap
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import contacts.core.entities.Contact
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import ru.vk.myproject.repository.EditContactRepositoryIml
import javax.inject.Inject

@HiltViewModel
class EditContactViewModel @Inject constructor(
    context: Application
) : AndroidViewModel(context) {

    private val repository = EditContactRepositoryIml(context)

    val messageContactChanged: LiveData<Boolean>
        get() = repository.messageContactChanged

    suspend fun getContact(lookupKey: String): Contact? {
        return repository.getContact(lookupKey)
    }

    fun updateContact(
        lookupKey: String,
        giveName: String,
        familyName: String,
        phone: String,
        photo: Bitmap
    ) {
        viewModelScope.launch {
            repository.updateContact(lookupKey, giveName, familyName, phone, photo)
        }
    }
}