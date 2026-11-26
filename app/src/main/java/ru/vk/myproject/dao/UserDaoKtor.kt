package ru.vk.myproject.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow
import ru.vk.myproject.dto.UserKtor
import ru.vk.myproject.entity.UserEntityKtor

@Dao
interface UserDaoKtor {
    @Insert
    suspend fun insertUser(userKtor: UserEntityKtor)

    @Query("SELECT * FROM users ORDER BY id DESC")
    fun getAllUsers(): Flow<List<UserEntityKtor>>

    @Update
    suspend fun updateUser(userKtor: UserEntityKtor)

    @Delete
    suspend fun deleteUser(userKtor: UserEntityKtor)

    @Query("SELECT * FROM users WHERE id = :userId")
    suspend fun getUserById(userId: Int): UserEntityKtor?


}