package ru.vk.myproject.viewmodel.contentsprovider.contacts

import android.app.Application
import android.graphics.Bitmap
import androidx.lifecycle.AndroidViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import ru.vk.myproject.repository.contentsprovider.contacts.AddContactRepositoryImpl
import javax.inject.Inject

@HiltViewModel
class AddContactViewModel @Inject constructor(
    context: Application
) : AndroidViewModel(context) {
    private val repository = AddContactRepositoryImpl(context)

    suspend fun addContact(
        givenName: String,
        familyName: String,
        phone: String,
        photo: Bitmap?
    ): Boolean {
        return repository.addContact(givenName, familyName, phone, photo)

    }

}