//package ru.vk.myproject.bd
//
//import android.content.Context
//import androidx.room.Room
//import dagger.Module
//import dagger.Provides
//import dagger.hilt.InstallIn
//import dagger.hilt.android.qualifiers.ApplicationContext
//import dagger.hilt.components.SingletonComponent
//import ru.vk.myproject.dao.UserDaoKtor
//import javax.inject.Singleton
//
//@Module
//@InstallIn(SingletonComponent::class)
//object DatabaseModule {
//
//    @Provides
//    @Singleton
//    fun provideDatabase(@ApplicationContext context: Context): bdRoomUsersForKtor {
//        return Room.databaseBuilder(
//            context,
//            bdRoomUsersForKtor::class.java,
//            "app_database"
//        ).build()
//    }
//
//    @Provides
//    fun provideUserDao(database: bdRoomUsersForKtor): UserDaoKtor {
//        return database.userDao()
//    }
//}