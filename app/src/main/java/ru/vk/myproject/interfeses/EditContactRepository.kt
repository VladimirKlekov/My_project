package ru.vk.myproject.interfeses

import android.graphics.Bitmap
import contacts.core.entities.Contact

interface EditContactRepository {
    suspend fun getContact(lookupKey: String): Contact?
    suspend fun updateContact(
        lookupKey: String,
        givenName: String,
        familyName: String,
        phone: String,
        photo: Bitmap
    )
}