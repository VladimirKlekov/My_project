package ru.vk.myproject.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import ru.vk.myproject.repository.EditContactRepositoryIml
import javax.inject.Inject

@HiltViewModel
class EditContactViewModel @Inject constructor(
    context: Application
) : AndroidViewModel(context) {

    private val repository = EditContactRepositoryIml(context)

    fun updateContactByRawId(
        contactId: String,
        newName: String?,
        newPhone: String?,
        newEmail: String?,
        newPhoto: String?
    ) {
        viewModelScope.launch {
            repository.updateContactByRawId(
                contactId,
                newName,
                newPhone,
                newEmail,
                newPhoto
            )
        }
    }
}