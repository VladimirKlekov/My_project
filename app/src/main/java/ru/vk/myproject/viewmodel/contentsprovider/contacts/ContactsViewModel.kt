package ru.vk.myproject.viewmodel.contentsprovider.contacts

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import contacts.core.entities.Contact
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import ru.vk.myproject.repository.contentsprovider.contacts.ContactsRepositoryImpl
import javax.inject.Inject

@HiltViewModel
class ContactsViewModel @Inject constructor(
    context: Application
) : AndroidViewModel(context){

    private val repository = ContactsRepositoryImpl(context)

    val listContacts: LiveData<List<Contact>>
        get() = repository.getListContacts

    init {
        viewModelScope.launch {
            try {
                repository.getListContacts()
            }catch (e:Exception){
                e.printStackTrace()
            }

        }
    }
}