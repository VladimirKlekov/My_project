package ru.vk.myproject.interfeses.contentsprovider.contacts

import android.graphics.Bitmap
import contacts.core.entities.Contact

interface EditContactRepository {
    suspend fun getContact(contactId: Long): Contact?
    suspend fun updateContact(
        contactId:Long,
        givenName: String,
        familyName: String,
        phone: String,
        photo: Bitmap
    )
}