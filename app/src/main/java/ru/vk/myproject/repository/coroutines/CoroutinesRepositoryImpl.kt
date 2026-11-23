package ru.vk.myproject.repository.coroutines

import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import ru.vk.myproject.dto.UserTest
import ru.vk.myproject.interfeses.coroutines.CoroutinesRepository
import javax.inject.Singleton
import kotlin.time.measureTime


@Singleton
class CoroutinesRepositoryImpl: CoroutinesRepository {
    /**пул потоков для сети, файлов и баз данны**/
    private val ioDispatcher: CoroutineDispatcher = Dispatchers.IO

    /**пул потоков для тяжёлых вычислений (сортировка, парсинг)**/
    private val defaultDispatcher: CoroutineDispatcher = Dispatchers.Default

    /** — запускается в вызвавшем потоке до первой точки приостановки**/
    private val unconfinedDispatcher: CoroutineDispatcher = Dispatchers.Unconfined

    override suspend fun getUserDispatchersIO(userId: Int): UserTest =withContext(ioDispatcher){
       return@withContext apiSimulation(userId)
    }
    override suspend fun getUserDispatchersDefault(userId: Int): UserTest =withContext(defaultDispatcher){
        return@withContext apiSimulation(userId)
    }

    override suspend fun getUserDispatchersUnconfined(userId: Int): UserTest =withContext(unconfinedDispatcher){
        return@withContext apiSimulation(userId)
    }

     fun apiSimulation(userId: Int): UserTest{
        val listUser = arrayListOf<UserTest>()
         val duration = measureTime {
             Thread.sleep(3000)
         }
        listUser.add(UserTest(1, "DispatchersIO","Выполнено за: ${duration.inWholeMilliseconds} мс"))
        listUser.add(UserTest(2, "Dispatchers.Default","Выполнено за: ${duration.inWholeMilliseconds} мс"))
        listUser.add(UserTest(3, "Dispatchers.Unconfined","Выполнено за: ${duration.inWholeMilliseconds} мс"))
        listUser.forEach { user->
            if(user.id == userId){

                return user
            }
        }
        return UserTest(0, "Нет пользователя", "Выполнено за: ${duration.inWholeMilliseconds} мс")
     }
}