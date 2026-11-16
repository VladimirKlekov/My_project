package ru.vk.myproject.interfeses.contentsprovider.contacts

import android.graphics.Bitmap

interface AddContactRepository {
    suspend fun addContact(
        givenName: String,
        familyName: String,
        phone: String, photo: Bitmap? = null
    ): Boolean
}