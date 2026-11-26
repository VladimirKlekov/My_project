package ru.vk.myproject.repository.server

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import ru.vk.myproject.api.ApiClient
import ru.vk.myproject.dto.UserKtor
import ru.vk.myproject.exception.ApiError
import ru.vk.myproject.interfeses.server.UserKtorRepository
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class UserKtorRepositoryImp @Inject constructor(
    private val apiClient: ApiClient
) : UserKtorRepository {

    override suspend fun getAllUsers(): List<UserKtor> = withContext(Dispatchers.IO) {
        var listUsersKtor = emptyList<UserKtor>()
        try {
            val response = apiClient.getService().getAllUser()
            if (!response.isSuccessful) {
                throw ApiError(response.code(), response.message())
            }
            val body = response.body()
            if (body != null) {
                listUsersKtor = body
            }

        } catch (e: Exception) {
            e.printStackTrace()
        }
        return@withContext listUsersKtor
    }

    override suspend fun deleteUserById(id: Int): Boolean = withContext(Dispatchers.IO) {
        try {
            val response = apiClient.getService().deleteUserById(id)
            if (!response.isSuccessful) {
                throw ApiError(response.code(), response.message())
            }

            val body = response.body()
            if (body != null) {
                return@withContext true
            }


        } catch (e: Exception) {
            e.printStackTrace()
        }
        return@withContext false
    }
}