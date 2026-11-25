//package ru.vk.myproject.bd
//
//import androidx.room.Dao
//import androidx.room.Database
//import androidx.room.Entity
//import androidx.room.Insert
//import androidx.room.PrimaryKey
//import androidx.room.Query
//import androidx.room.RoomDatabase
//import androidx.room.Transaction
//import kotlinx.serialization.Serializable
//import java.util.UUID
//
//
//@Serializable
//@Entity(tableName = "users")
//data class UserKtor(
//    @PrimaryKey(autoGenerate = true) val id: Int = 0,
//    val login: String,
//    val password:String,
//    val token:String
//)
//
//@Dao
//interface UsersDao {
//
//    @Query("SELECT EXISTS(SELECT 1 FROM users)")
//    suspend fun getTest(): Boolean
//
//    @Insert
//    suspend fun insertUser(user: UserKtor)
//
//    @Transaction
//    suspend fun registerAndGetToken(login: String, password: String): String {
//
//        val generatedToken = UUID.randomUUID().toString()
//
//        val user = UserKtor(
//           login = login,
//            password = password,
//            token = generatedToken
//        )
//
//        insertUser(user)
//        println("ТОООООООООООООООООООКЕН $generatedToken")
//        return generatedToken
//    }
//}
//
//@Database(entities = [UserKtor::class], version = 1)
//abstract class AppDatabase : RoomDatabase() {
//    abstract fun usersDao(): UsersDao
//}