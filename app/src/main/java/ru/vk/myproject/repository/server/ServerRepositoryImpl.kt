package ru.vk.myproject.repository.server

import android.content.Context
import androidx.lifecycle.MutableLiveData
import contacts.core.entities.Contact
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext
import ru.vk.myproject.api.ApiClient
import ru.vk.myproject.api.KtorApiService
import ru.vk.myproject.dto.Test
import ru.vk.myproject.dto.UserKtor
import ru.vk.myproject.interfeses.server.ServerRepository
import ru.vk.myproject.storage.TokenStorage
import java.net.Inet4Address
import java.net.NetworkInterface
import javax.inject.Inject

class ServerRepositoryImpl @Inject constructor(
    private val apiClient: ApiClient,
    @ApplicationContext private val context: Context
) :
    ServerRepository {
    private val tokenStorage: TokenStorage = TokenStorage(context)
    val successfulRegistration = MutableLiveData<Boolean>()

    override suspend fun getTest(): String = withContext(Dispatchers.IO) {
        try {
            val test = apiClient.getService().getTestEnableServer(Test("test"))
            return@withContext test.string
        } catch (e: Exception) {
            return@withContext e.message.toString()

        }
    }


    override suspend fun insertUser(userKtor: UserKtor) {
        try {
            val user = apiClient.getService().insertUser(userKtor)
            if(user.token.isNotEmpty()) {
                tokenStorage.saveAccessToken(user.token)
                successfulRegistration.value = true
            }else{
                successfulRegistration.value = false
            }

        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    override suspend fun getLocalIpAddress(): String? = withContext(Dispatchers.IO) {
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