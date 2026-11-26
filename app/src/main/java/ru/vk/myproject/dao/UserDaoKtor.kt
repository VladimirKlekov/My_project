package ru.vk.myproject.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow
import ru.vk.myproject.entity.UserEntityKtor

@Dao
interface UserDaoKtor {
    @Insert
    suspend fun insertUser(userKtor: UserEntityKtor)

    @Query("SELECT * FROM users ORDER BY id DESC")
    fun getAllUsers(): Flow<List<UserEntityKtor>>

    @Update
    suspend fun updateUser(userKtor: UserEntityKtor)

    @Query("DELETE FROM users WHERE id = :userId")
    suspend fun deleteUser(userId: Int)

    @Query("SELECT * FROM users WHERE id = :userId")
    suspend fun getUserById(userId: Int): UserEntityKtor?


}