package ru.vk.myproject.repository

import android.content.ContentResolver
import android.content.ContentUris
import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.provider.ContactsContract
import ru.vk.myproject.dto.ContactDetails
import ru.vk.myproject.interfeses.ContactRepository
import javax.inject.Singleton


@Singleton
class ContactRepositoryImpl(private val context: Context) : ContactRepository {

    override suspend fun queryContentResolverContact(contactId: String): ContactDetails {

        val contentResolver = context.contentResolver
        var displayName = ""
        val phones = mutableSetOf<String>()
        val emails = mutableSetOf<String>()

        val projection = arrayOf(
            ContactsContract.Data.MIMETYPE,
            ContactsContract.Data.DISPLAY_NAME,
            ContactsContract.CommonDataKinds.Phone.NUMBER,
            ContactsContract.CommonDataKinds.Email.ADDRESS
        )

        val selection =
            "${ContactsContract.Data.CONTACT_ID} = ? AND ${ContactsContract.Data.MIMETYPE} IN (?, ?)"

        val selectionArgs = arrayOf(
            contactId,
            ContactsContract.CommonDataKinds.Phone.CONTENT_ITEM_TYPE,
            ContactsContract.CommonDataKinds.Email.CONTENT_ITEM_TYPE
        )

        contentResolver.query(
            ContactsContract.Data.CONTENT_URI,
            projection,
            selection,
            selectionArgs,
            null
        )?.use { cursor ->
            val mimeIndex = cursor.getColumnIndex(ContactsContract.Data.MIMETYPE)
            val nameIndex = cursor.getColumnIndex(ContactsContract.Data.DISPLAY_NAME)
            val phoneIndex = cursor.getColumnIndex(ContactsContract.CommonDataKinds.Phone.NUMBER)
            val emailIndex = cursor.getColumnIndex(ContactsContract.CommonDataKinds.Email.ADDRESS)

            while (cursor.moveToNext()) {
                if (displayName.isEmpty() && nameIndex != -1) {
                    displayName = cursor.getString(nameIndex) ?: ""
                }

                when (cursor.getString(mimeIndex)) {
                    ContactsContract.CommonDataKinds.Phone.CONTENT_ITEM_TYPE -> {
                        if (phoneIndex != -1) {
                            cursor.getString(phoneIndex)?.let { phones.add(it) }
                        }
                    }

                    ContactsContract.CommonDataKinds.Email.CONTENT_ITEM_TYPE -> {
                        if (emailIndex != -1) {
                            cursor.getString(emailIndex)?.let { emails.add(it) }
                        }
                    }
                }
            }
        }


        val photo = getContactPhoto(contentResolver, contactId.toLong())

        return ContactDetails(
            id = contactId,
            name = displayName,
            phones = phones.toList(),
            emails = emails.toList(),
            photo = photo
        )
    }

    private fun getContactPhoto(contentResolver: ContentResolver, contactId: Long): Bitmap? {
        val contactUri =
            ContentUris.withAppendedId(ContactsContract.Contacts.CONTENT_URI, contactId)

        val inputStream = ContactsContract.Contacts.openContactPhotoInputStream(
            contentResolver,
            contactUri,
            true
        )

        return inputStream?.use { stream ->
            BitmapFactory.decodeStream(stream)
        }
    }
}