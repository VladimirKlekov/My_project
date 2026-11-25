package ru.vk.myproject.repository.server

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext
import ru.vk.myproject.api.ApiClient
import ru.vk.myproject.api.KtorApiService
import ru.vk.myproject.dto.Test
import ru.vk.myproject.dto.UserKtor
import ru.vk.myproject.interfeses.server.ServerRepository
import java.net.Inet4Address
import java.net.NetworkInterface
import javax.inject.Inject

class ServerRepositoryImpl @Inject constructor(private val apiClient: ApiClient): ServerRepository {


    override suspend fun getTest(): Result<Test> {
            return try {
              val test = apiClient.getService().getTestEnableServer(Test("test"))
                println("ЕЕЕЕЕЕЕЕЕЕЕЕЕЕЕЕСЕ $test")
                Result.success(test)
            } catch (e: Exception) {
                println("ОШИБКАААААААААААА ${e.message} ")
                Result.failure(e)
            }
    }

    override fun getAllUsers(): Flow<List<UserKtor>> {
        TODO("Not yet implemented")
    }

    override suspend fun insertUser(userKtor: UserKtor) {
        TODO("Not yet implemented")
    }

    override suspend fun updateUser(userKtor: UserKtor) {
        TODO("Not yet implemented")
    }

    override suspend fun deleteUser(userKtor: UserKtor) {
        TODO("Not yet implemented")
    }

    override suspend fun getUserById(userId: Int): UserKtor? {
        TODO("Not yet implemented")
    }

    override suspend fun getLocalIpAddress(): String? = withContext(Dispatchers.IO){
        val interfaces = NetworkInterface.getNetworkInterfaces() ?: return@withContext null
        for (intf in interfaces) {
            if (!intf.isUp || intf.isLoopback) continue
            for (addr in intf.inetAddresses) {
                if (!addr.isLoopbackAddress && addr is Inet4Address) {
                    return@withContext addr.hostAddress
                }
            }
        }
        return@withContext null
    }
}