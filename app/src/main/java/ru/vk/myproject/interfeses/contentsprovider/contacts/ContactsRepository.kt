package ru.vk.myproject.interfeses.contentsprovider.contacts

interface ContactsRepository {
    suspend fun getListContacts()
}