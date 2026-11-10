package ru.vk.myproject.interfeses

interface ContactsRepository {
    suspend fun queryContentResolverContact()
    suspend fun insertContentResolverContact()
    suspend fun updateContentResolverContact()
    suspend fun deleteContentResolverContact()
}