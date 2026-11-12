package ru.vk.myproject.dto


data class ContactDetails(
    val id: String,
    val name: String?,
    val photoUri: String?,
    val phoneNumbers: List<String>,
    val emails: List<String>
)
