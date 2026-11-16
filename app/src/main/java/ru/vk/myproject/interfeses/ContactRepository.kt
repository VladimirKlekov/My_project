package ru.vk.myproject.interfeses


import contacts.core.entities.Contact

interface ContactRepository {
    suspend fun queryContentResolverContact(contactId: Long): Contact?
    suspend fun deleteContact(contactId: Long)
}