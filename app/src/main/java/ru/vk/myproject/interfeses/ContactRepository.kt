package ru.vk.myproject.interfeses


import contacts.core.entities.Contact
import ru.vk.myproject.dto.ContactDetails

interface ContactRepository {
    suspend fun queryContentResolverContact(lookupKey:String): Contact?
}