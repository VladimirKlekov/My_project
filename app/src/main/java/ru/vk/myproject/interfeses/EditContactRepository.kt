package ru.vk.myproject.interfeses

interface EditContactRepository {
    suspend fun updateContactByRawId(
        contactId: String,
        newName: String?,
        newPhone: String?,
        newEmail: String?,
        newPhoto: String?
    )
}