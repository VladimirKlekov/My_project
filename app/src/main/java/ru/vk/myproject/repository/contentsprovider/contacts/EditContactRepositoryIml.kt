package ru.vk.myproject.repository.contentsprovider.contacts

import android.content.Context
import android.graphics.Bitmap
import androidx.lifecycle.MutableLiveData
import contacts.core.Contacts
import contacts.core.entities.Contact
import contacts.core.entities.PhoneEntity
import contacts.core.equalTo
import contacts.core.util.PhotoData
import contacts.core.util.addPhone
import contacts.core.util.setName
import contacts.core.util.setPhoto
import ru.vk.myproject.interfeses.contentsprovider.contacts.EditContactRepository
import javax.inject.Singleton

@Singleton
class EditContactRepositoryIml(private val context: Context) : EditContactRepository {

    val messageContactChanged = MutableLiveData<Boolean>()

    override suspend fun getContact(contactId: Long): Contact? {
        val contacts = Contacts(context)
            .query()
            .where { Contact.Id equalTo contactId }
            .find()
            .firstOrNull()

        return contacts
    }

    override suspend fun updateContact(
        contactId: Long,
        givenName: String,
        familyName: String,
        phone: String,
        photo: Bitmap
    ) {
        val contactsApi = Contacts(context)
        val contact = contactsApi
            .query()
            .where { Contact.Id equalTo contactId }
            .find()
            .firstOrNull() ?: return

        val mutableContact = contact.mutableCopy {
            val primaryRawContact = rawContacts.firstOrNull() ?: return@mutableCopy
            primaryRawContact.setName {
                this.givenName = givenName
                this.familyName = familyName
            }

            primaryRawContact.setPhoto(PhotoData.from(photo))

            val existingPhone = primaryRawContact.phones.firstOrNull()
            if (existingPhone != null) {
                existingPhone.number = phone
            } else {
                primaryRawContact.addPhone {
                    number = phone
                    type = PhoneEntity.Type.MOBILE
                }
            }
        }

        val updateResult = contactsApi
            .update()
            .contacts(mutableContact)
            .commit()

        if (updateResult.isSuccessful) {
            messageContactChanged.value = true
        }
    }
}