package ru.vk.myproject.bd

import androidx.room.Database
import androidx.room.RoomDatabase
import ru.vk.myproject.dao.UserDaoKtor
import ru.vk.myproject.entity.UserEntityKtor

@Database(entities = [UserEntityKtor::class], version = 1, exportSchema = true)
abstract class bdRoomUsersForKtor: RoomDatabase() {
    abstract fun userDaoKtor(): UserDaoKtor
}