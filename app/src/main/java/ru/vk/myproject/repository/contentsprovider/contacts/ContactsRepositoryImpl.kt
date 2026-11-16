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
/**
 * val cursor = contentResolver.query(
 *     uri,        // Ссылка на источник данных (например, MediaStore или Contacts)
 *     projection, // Массив столбцов, которые нужно получить
 *     selection,  // Условие WHERE (фильтрация)
 *     selectionArgs, // Аргументы для selection
 *     sortOrder   // Сортировка
 * )
 *
 * query()	Выполняет запрос к провайдеру и возвращает результат в виде курсора.
 * insert()	Вставляет новую строку в таблицу. Возвращает URI вставленной строки или null, если не удалось.
 * update()	Обновляет существующие строки.
 * delete()	Удаляет строки по заданным условиям.
 * openInputStream()	Открывает поток для чтения данных по URI.
 * openOutputStream()	Открывает поток для записи данных по URI.
 * openFileDescriptor()	Открывает дескриптор файла для операций с поддержкой позиционирования (seek).
 *
 *
 * val contentResolver = context.contentResolver
 *             // Запрашиваю список контактов
 *             val listContactsBd = arrayOf(
 *                 ContactsContract.Contacts._ID,
 *                 ContactsContract.Contacts.DISPLAY_NAME,
 *                 ContactsContract.Contacts.PHOTO_THUMBNAIL_URI
 *             )
 *
 *             contentResolver.query(
 *                 ContactsContract.Contacts.CONTENT_URI,
 *                 listContactsBd,
 *                 null,
 *                 null,
 *                 "${ContactsContract.Contacts.DISPLAY_NAME_PRIMARY} ASC"//сортирую по алфавиту
 *             )?.use { cursor ->
 *                 val idIndex = cursor.getColumnIndexOrThrow(ContactsContract.Contacts._ID)
 *                 val nameIndex = cursor.getColumnIndexOrThrow(ContactsContract.Contacts.DISPLAY_NAME)
 *                 val photoUriIndex =
 *                     cursor.getColumnIndexOrThrow(ContactsContract.Contacts.PHOTO_THUMBNAIL_URI)
 *
 *                 while (cursor.moveToNext()) {
 *                     val contactId = cursor.getString(idIndex)
 *                     val name = cursor.getString(nameIndex)
 *                     val photoUri = cursor.getString(photoUriIndex)
 *
 *                     val contact = ContactItem(
 *                         id = contactId,
 *                         name = name,
 *                         photoUri = photoUri
 *                     )
 *                     val currentList = getListContacts.value ?: emptyList()
 *                     getListContacts.value = currentList + contact
 * //                    listContacts.add(contact)
 *
 *
 *                 }
 *             }
 * //            getListContacts.value = listContacts
 * **/