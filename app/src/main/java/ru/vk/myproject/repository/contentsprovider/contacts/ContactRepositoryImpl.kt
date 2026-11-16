package ru.vk.myproject.repository.contentsprovider.contacts

import android.content.Context
import androidx.lifecycle.MutableLiveData
import contacts.core.Contacts
import contacts.core.entities.Contact
import contacts.core.equalTo
import ru.vk.myproject.interfeses.contentsprovider.contacts.ContactRepository
import javax.inject.Singleton

@Singleton
class ContactRepositoryImpl(private val context: Context) : ContactRepository {

    val messageContactDelete = MutableLiveData<Boolean>()

    override suspend fun queryContentResolverContact(contactId: Long): Contact? {

        val contacts = Contacts(context)
            .query()
            .where { Contact.Id equalTo contactId }
            .find()
            .firstOrNull()

        return contacts

    }

    override suspend fun deleteContact(contactId: Long) {
        val deleteResult = Contacts(context)
            .delete()
            .contactsWithId(contactId)
            .commit()

        if (deleteResult.isSuccessful)
            messageContactDelete.value == true
    }
}


/**
 * //        val contentResolver = context.contentResolver
 * //        var name: String? = null
 * //        var photoUri: String? = null
 * //        val phoneNumbers = mutableListOf<String>()
 * //        val emails = mutableListOf<String>()
 * //
 * //
 * //        val contactProjection = arrayOf(
 * //            ContactsContract.Contacts.DISPLAY_NAME,
 * //            ContactsContract.Contacts.PHOTO_URI
 * //        )
 * //        contentResolver.query(
 * //            ContactsContract.Contacts.CONTENT_URI,
 * //            contactProjection,
 * //            "${ContactsContract.Contacts._ID} = ?",
 * //            arrayOf(contactId),
 * //            null
 * //        )?.use { cursor ->
 * //            if (cursor.moveToFirst()) {
 * //                val nameIdx = cursor.getColumnIndex(ContactsContract.Contacts.DISPLAY_NAME)
 * //                val photoIdx = cursor.getColumnIndex(ContactsContract.Contacts.PHOTO_URI)
 * //
 * //                if (nameIdx != -1) name = cursor.getString(nameIdx)
 * //                if (photoIdx != -1) photoUri = cursor.getString(photoIdx)
 * //            }
 * //        }
 * //
 * //        val phoneProjection = arrayOf(ContactsContract.CommonDataKinds.Phone.NUMBER)
 * //        contentResolver.query(
 * //            ContactsContract.CommonDataKinds.Phone.CONTENT_URI,
 * //            phoneProjection,
 * //            "${ContactsContract.CommonDataKinds.Phone.CONTACT_ID} = ?",
 * //            arrayOf(contactId),
 * //            null
 * //        )?.use { cursor ->
 * //            val numberIdx = cursor.getColumnIndex(ContactsContract.CommonDataKinds.Phone.NUMBER)
 * //            if (numberIdx != -1) {
 * //                while (cursor.moveToNext()) {
 * //                    cursor.getString(numberIdx)?.let { phoneNumbers.add(it) }
 * //                }
 * //            }
 * //        }
 * //
 * //        val emailProjection = arrayOf(ContactsContract.CommonDataKinds.Email.ADDRESS)
 * //        contentResolver.query(
 * //            ContactsContract.CommonDataKinds.Email.CONTENT_URI,
 * //            emailProjection,
 * //            "${ContactsContract.CommonDataKinds.Email.CONTACT_ID} = ?",
 * //            arrayOf(contactId),
 * //            null
 * //        )?.use { cursor ->
 * //            val emailIdx = cursor.getColumnIndex(ContactsContract.CommonDataKinds.Email.ADDRESS)
 * //            if (emailIdx != -1) {
 * //                while (cursor.moveToNext()) {
 * //                    cursor.getString(emailIdx)?.let { emails.add(it) }
 * //                }
 * //            }
 * //        }
 * //
 * //        return ContactDetails(
 * //            id = contactId,
 * //            name = name,
 * //            photoUri = photoUri,
 * //            phoneNumbers = phoneNumbers,
 * //            emails = emails
 * //        )
 * **/