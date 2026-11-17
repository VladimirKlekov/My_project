package ru.vk.myproject.viewmodel.contentsprovider.contacts

import android.app.Application
import android.graphics.Bitmap
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import contacts.core.entities.Contact
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import ru.vk.myproject.repository.contentsprovider.contacts.EditContactRepositoryIml
import javax.inject.Inject

@HiltViewModel
class EditContactViewModel @Inject constructor(
    context: Application
) : AndroidViewModel(context) {

    private val repository = EditContactRepositoryIml(context)

    val messageContactChanged: LiveData<Boolean>
        get() = repository.messageContactChanged

    suspend fun getContact(contactId: Long): Contact? {
        return repository.getContact(contactId)
    }

    fun updateContact(
        contactId: Long,
        giveName: String,
        familyName: String,
        phone: String,
        photo: Bitmap
    ) {
        viewModelScope.launch {
            repository.updateContact(contactId, giveName, familyName, phone, photo)
        }
    }
}