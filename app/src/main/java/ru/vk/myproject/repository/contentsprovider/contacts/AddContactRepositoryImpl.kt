package ru.vk.myproject.repository.contentsprovider.contacts

import android.content.Context
import android.graphics.Bitmap
import contacts.core.Contacts
import contacts.core.entities.NewRawContact
import contacts.core.entities.PhoneEntity
import contacts.core.util.PhotoData
import contacts.core.util.addPhone
import contacts.core.util.setName
import contacts.core.util.setPhoto
import ru.vk.myproject.interfeses.contentsprovider.contacts.AddContactRepository
import javax.inject.Singleton

@Singleton
class AddContactRepositoryImpl(private val context: Context) : AddContactRepository {
    override suspend fun addContact(
        givenName: String,
        familyName: String,
        phone: String,
        photo: Bitmap?
    ): Boolean {
        val newRawContact = NewRawContact().apply {
            setName {
                this.givenName = givenName
                this.familyName = familyName
            }
            addPhone {
                number = phone
                type = PhoneEntity.Type.MOBILE
            }
            if (photo != null) {
                setPhoto(PhotoData.from(photo))
            }
        }

        val insertResult = Contacts(context)
            .insert()
            .rawContacts(newRawContact)
            .commit()

        return insertResult.isSuccessful
    }
}