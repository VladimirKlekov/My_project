package ru.vk.myproject.interfeses

interface ContactsRepository {
    suspend fun getListContacts()
}