package ru.vk.myproject.dto

data class Contact(
    val id: String,
    val name: String,
    val phoneNumber: String?,
//    val email: String,
    val photoUri: String?
)
