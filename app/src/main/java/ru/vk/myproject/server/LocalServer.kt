package ru.vk.myproject.server


import android.util.Log
import io.ktor.server.application.ServerReady
import io.ktor.server.cio.*
import io.ktor.server.engine.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import io.ktor.http.ContentType
import io.ktor.server.plugins.contentnegotiation.ContentNegotiation
import io.ktor.server.request.receive
import io.ktor.server.application.install
import io.ktor.server.plugins.contentnegotiation.ContentNegotiation
import io.ktor.serialization.gson.gson
import ru.vk.myproject.dto.Test

class LocalKtorServer(private val port: Int = 8080) {
    private var server: EmbeddedServer<CIOApplicationEngine, CIOApplicationEngine.Configuration>? = null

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
                        val requestData = call.receive<Test>()
                        call.respond(Test("ответ"))
                    }
                    get("/status") {
                        call.respondText("OK")
                    }
                    get("/test") {
                        call.respondText("OK")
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