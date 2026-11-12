package ru.vk.myproject.dto

import android.graphics.Bitmap

data class ContactDetails(
    val id: String,
    val name: String,
    val phones: List<String>,
    val emails: List<String>,
    val photo: Bitmap?
)
