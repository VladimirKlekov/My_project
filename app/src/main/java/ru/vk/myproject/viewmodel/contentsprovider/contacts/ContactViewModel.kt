package ru.vk.myproject.viewmodel.contentsprovider.contacts

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import contacts.core.entities.Contact
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import ru.vk.myproject.repository.contentsprovider.contacts.ContactRepositoryImpl
import javax.inject.Inject

@HiltViewModel
class ContactViewModel @Inject constructor(
    context: Application
) : AndroidViewModel(context) {

    private val repository = ContactRepositoryImpl(context)

    val messageContactDelete: LiveData<Boolean>
        get() = repository.messageContactDelete

    suspend fun getDataContactById(contactId: Long): Contact? {
        return repository.queryContentResolverContact(contactId)
    }

    fun deleteContact(contactId: Long) {
        viewModelScope.launch {
            repository.deleteContact(contactId)
        }

    }
}