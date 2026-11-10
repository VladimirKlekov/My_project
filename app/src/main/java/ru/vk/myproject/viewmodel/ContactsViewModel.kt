package ru.vk.myproject.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import ru.vk.myproject.dto.Contact
import ru.vk.myproject.repository.ContactsRepositoryImpl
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
                repository.queryContentResolverContact()
            }catch (e:Exception){
                println("Ошибка Viiiiiiiiiiiiiiiiiiiiiiiew $e. message ")
                e.printStackTrace()
            }

        }
    }
}