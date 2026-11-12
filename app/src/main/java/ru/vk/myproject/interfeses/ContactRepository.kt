package ru.vk.myproject.interfeses

import ru.vk.myproject.dto.Contact
import ru.vk.myproject.dto.ContactDetails

interface ContactRepository {
    suspend fun queryContentResolverContact(contactId: String): ContactDetails
}