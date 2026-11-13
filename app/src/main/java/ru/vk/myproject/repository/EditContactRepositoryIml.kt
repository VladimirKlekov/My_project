package ru.vk.myproject.repository


import android.content.ContentValues
import android.content.Context
import android.provider.ContactsContract
import ru.vk.myproject.interfeses.EditContactRepository
import javax.inject.Singleton

@Singleton
class EditContactRepositoryIml(private val context: Context) : EditContactRepository {

    override suspend fun updateContactByRawId(
        contactId: String,
        newName: String?,
        newPhone: String?,
        newEmail: String?,
        newPhoto: String?
    ) {

        context.contentResolver.apply {
            if (!android.provider.ContactsContract.Contacts.CONTENT_URI.toString()
                    .contains("_id")
            ) {
                throw SecurityException("Cannot update contacts from this provider")
            }
        }

        if (contactId.isEmpty()) {
            throw IllegalArgumentException("Contact ID cannot be empty")
        }

        val values = ContentValues()
        if (newName?.isNotEmpty() ?: false) {
            values.put(ContactsContract.CommonDataKinds.StructuredName.DISPLAY_NAME, newName)
        }
        if (newPhone?.isNotEmpty() ?: false) {
            values.put(ContactsContract.CommonDataKinds.Phone.NUMBER, newPhone)
        }
        if (newEmail?.isNotEmpty() ?: false) {
            values.put(ContactsContract.CommonDataKinds.Email.ADDRESS, newEmail)
        }
        if (newPhoto?.isNotEmpty() ?: false) {
            values.put(ContactsContract.CommonDataKinds.Photo.PHOTO, newPhoto)
        }

        val where =
            "${ContactsContract.Data.CONTACT_ID} = ? AND ${ContactsContract.Data.MIMETYPE} = ?"
        val whereArgs = arrayOf(contactId, ContactsContract.CommonDataKinds.Phone.CONTENT_ITEM_TYPE)

        context.contentResolver.update(
            ContactsContract.Data.CONTENT_URI,
            values,
            where,
            whereArgs
        )
    }
}