package ru.vk.myproject.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import ru.vk.myproject.dto.ContactDetails
import ru.vk.myproject.repository.ContactRepositoryImpl
import javax.inject.Inject

@HiltViewModel
class ContactViewModel @Inject constructor(
    context: Application
) : AndroidViewModel(context) {

    private val repository = ContactRepositoryImpl(context)


    suspend fun getDataContactById(contactId: String): ContactDetails {
        return repository.queryContentResolverContact(contactId)
    }
}