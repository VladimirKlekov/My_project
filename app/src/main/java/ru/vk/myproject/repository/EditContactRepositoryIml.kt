package ru.vk.myproject.repository

import android.content.Context
import android.graphics.Bitmap
import androidx.lifecycle.MutableLiveData
import contacts.core.Contacts
import contacts.core.entities.Contact
import contacts.core.entities.PhoneEntity
import contacts.core.util.PhotoData
import contacts.core.util.addPhone
import contacts.core.util.phones
import contacts.core.util.setName
import contacts.core.util.setPhoto
import ru.vk.myproject.interfeses.EditContactRepository
import javax.inject.Singleton

@Singleton
class EditContactRepositoryIml(private val context: Context) : EditContactRepository {

    val messageContactChanged = MutableLiveData<Boolean>()

    override suspend fun getContact(lookupKey: String): Contact? {
        val contacts = Contacts(context)
            .lookupQuery()
            .whereLookupKeyMatches(lookupKey)
            .find()
            .firstOrNull()

        return contacts
    }

    override suspend fun updateContact(
        lookupKey: String,
        givenName: String,
        familyName: String,
        phone: String,
        photo: Bitmap
    ) {
        val contactsApi = Contacts(context)
        val contact = contactsApi
            .lookupQuery()
            .whereLookupKeyMatches(lookupKey)
            .find()
            .firstOrNull() ?: return

        val mutableContact = contact.mutableCopy {
            setName {
                this.givenName = givenName
                this.familyName = familyName
            }
            setPhoto(PhotoData.from(photo))

            val existingPhone = phones().firstOrNull()
            if (existingPhone != null) {
                existingPhone.number = phone
            } else {
                addPhone {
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