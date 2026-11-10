package ru.vk.myproject.repository

import android.content.Context
import android.graphics.BitmapFactory
import android.net.Uri
import android.provider.ContactsContract
import androidx.lifecycle.MutableLiveData
import ru.vk.myproject.dto.Contact
import ru.vk.myproject.interfeses.ContactsRepository
import javax.inject.Singleton
import androidx.core.net.toUri

@Singleton
class ContactsRepositoryImpl(private val context: Context) : ContactsRepository {

    val getListContacts = MutableLiveData<List<Contact>>()
    private val listContacts = ArrayList<Contact>()

    override suspend fun queryContentResolverContact() {
        try {val contentResolver = context.contentResolver
            // Запрашиваю список контактов
            val listContactsBd = arrayOf(
                ContactsContract.Contacts._ID,
                ContactsContract.Contacts.DISPLAY_NAME,
                ContactsContract.Contacts.HAS_PHONE_NUMBER,
                ContactsContract.Contacts.PHOTO_THUMBNAIL_URI
            )

            contentResolver.query(
                ContactsContract.Contacts.CONTENT_URI,
                listContactsBd,
                null,
                null,
                "${ContactsContract.Contacts.DISPLAY_NAME_PRIMARY} ASC"//сортирую по алфавиту
            )?.use { cursor -> // .use автоматически закроет курсор, предотвращая утечку памяти
                val idIndex = cursor.getColumnIndex(ContactsContract.Contacts._ID)
                val nameIndex = cursor.getColumnIndex(ContactsContract.Contacts.DISPLAY_NAME)
                val hasPhoneIndex = cursor.getColumnIndex(ContactsContract.Contacts.HAS_PHONE_NUMBER)
                val photoUriIndex = cursor.getColumnIndex(ContactsContract.Contacts.PHOTO_THUMBNAIL_URI)

                while (cursor.moveToNext()) {
                    val contactId = cursor.getString(idIndex)
                    val name = cursor.getString(nameIndex)
                    val hasPhoneNumber = cursor.getInt(hasPhoneIndex) > 0
                    val photoUri = cursor.getString(photoUriIndex)







//                    Log.d("ContactsReader", "Контакт: $name (ID: $contactId)")

                    // Если у контакта есть номера телефонов, читаю их из другой таблицы
                    if (hasPhoneNumber) {
                        val phoneSelection = "${ContactsContract.CommonDataKinds.Phone.CONTACT_ID} = ?"

                        contentResolver.query(
                            ContactsContract.CommonDataKinds.Phone.CONTENT_URI,
                            arrayOf(ContactsContract.CommonDataKinds.Phone.NUMBER),
                            phoneSelection,
                            arrayOf(contactId),
                            null
                        )?.use { phoneCursor ->
                            val numberIndex =
                                phoneCursor.getColumnIndex(ContactsContract.CommonDataKinds.Phone.NUMBER)
                            while (phoneCursor.moveToNext()) {
                                val phoneNumber = phoneCursor.getString(numberIndex)
//                                Log.d("ContactsReader", "   Телефон: $phoneNumber")


                                    val contact = Contact(
                                        id = contactId,
                                        name = name,
                                        phoneNumber = phoneNumber,
                                        photoUri = photoUri
                                    )
                                    listContacts.add(contact)

                                }
                            }


                    }
                }
            }
            getListContacts.value = listContacts
        }catch (e: Exception){
        println("Ошшшшшшшшшшшшшшшшибка репозиторий ${e.message} ${e.printStackTrace()}")
    }}

    override suspend fun insertContentResolverContact() {
        TODO("Not yet implemented")
    }

    override suspend fun updateContentResolverContact() {
        TODO("Not yet implemented")
    }

    override suspend fun deleteContentResolverContact() {
        TODO("Not yet implemented")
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
 * **/