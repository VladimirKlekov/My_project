package ru.vk.myproject.repository.contentsprovider.contacts

import android.content.Context
import androidx.lifecycle.MutableLiveData
import contacts.core.Contacts
import contacts.core.entities.Contact
import ru.vk.myproject.interfeses.contentsprovider.contacts.ContactsRepository
import javax.inject.Singleton

@Singleton
class ContactsRepositoryImpl(private val context: Context) : ContactsRepository {

    val getListContacts = MutableLiveData<List<Contact>>(emptyList())

    override suspend fun getListContacts() {
        try {
            val contacts = Contacts(context).query().find()
            getListContacts.value = contacts.toList()

        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
}
