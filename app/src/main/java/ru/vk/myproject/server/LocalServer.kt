package ru.vk.myproject.server

import android.util.Log
import io.ktor.server.application.ServerReady
import io.ktor.server.cio.*
import io.ktor.server.engine.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import io.ktor.server.plugins.contentnegotiation.ContentNegotiation
import io.ktor.server.request.receive
import io.ktor.server.application.install
import io.ktor.serialization.gson.gson
import kotlinx.coroutines.flow.first
import ru.vk.myproject.dao.UserDaoKtor
import ru.vk.myproject.dto.Test
import ru.vk.myproject.dto.TokenKtor
import ru.vk.myproject.dto.UserKtor
import ru.vk.myproject.entity.UserEntityKtor
import java.util.UUID
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class LocalKtorServer @Inject constructor(private val userDaoKtor: UserDaoKtor) {
    private var server: EmbeddedServer<CIOApplicationEngine, CIOApplicationEngine.Configuration>? =
        null
    private val port: Int = 8080

    @Volatile
    var isRunning: Boolean = false
        private set

    fun start(onReady: (() -> Unit)? = null) {
        if (server != null) return

        try {
            server = embeddedServer(CIO, port = port, host = "0.0.0.0") {
                install(ContentNegotiation) {
                    gson()
                }
                // Событие срабатывает ровно в тот момент, когда порт открыт и сервер готов
                monitor.subscribe(ServerReady) {
                    isRunning = true
                    Log.i("LocalKtorServer", "СЕРВЕР ЗАПУЩЕН на порту $port")
                    println("СЕРВЕР ЗАПУЩЕН на порту $port")
                    onReady?.invoke()
                }

                routing {
                    post("/test") {
                        call.receive<Test>()
                        call.respond(Test("Сервер запущен на порту $port"))
                    }
                    post("/users/add") {
                        val receiveUser = call.receive<UserKtor>()
                        val tokenSr = UUID.randomUUID().toString()
                        val newUser = UserEntityKtor(
                            id = receiveUser.id,
                            login = receiveUser.login,
                            password = receiveUser.password,
                            token = tokenSr
                        )

                        userDaoKtor.insertUser(newUser)
                        call.respond(TokenKtor(tokenSr))
                    }
                    get("/users") {
                        val listUsers = userDaoKtor.getAllUsers().first()
                        call.respond(listUsers)
                    }
                    delete("/users/delete{id}") {
                        val deleteUserId = call.parameters["id"]?.toInt()
                        if (deleteUserId != null) {
                            userDaoKtor.deleteUser(deleteUserId)
                        }
                    }

                }
            }.start(wait = false)
        } catch (e: Exception) {
            isRunning = false
            server = null
            Log.e("LocalKtorServer", "Ошибка запуска сервера: ${e.message}", e)
        }
    }

    fun stop() {
        server?.stop(gracePeriodMillis = 500, timeoutMillis = 1000)
        server = null
        isRunning = false
        Log.i("LocalKtorServer", "Сервер остановлен")
    }
}