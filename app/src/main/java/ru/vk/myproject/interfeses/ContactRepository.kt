package ru.vk.myproject.interfeses


import contacts.core.entities.Contact

interface ContactRepository {
    suspend fun queryContentResolverContact(lookupKey:String): Contact?
    suspend fun deleteContact(lookupKey:String)
}