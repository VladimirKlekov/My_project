//package ru.vk.myproject.api
//
//import io.ktor.client.*
//import io.ktor.client.engine.okhttp.*
//import io.ktor.client.plugins.contentnegotiation.*
//import io.ktor.client.request.*
//import io.ktor.serialization.kotlinx.json.*
//import io.ktor.client.call.body
//import io.ktor.client.request.post
//import io.ktor.client.request.setBody
//import io.ktor.client.statement.bodyAsText
//import io.ktor.http.ContentType
//import io.ktor.http.HttpStatusCode
//import io.ktor.http.contentType
//
//class ApiServiceKtor(private val baseUrl: String) {
//    private val client = HttpClient(OkHttp) {
//        install(ContentNegotiation) {
//            json()
//        }
//    }
//
//    suspend fun registerAndGetToken(login: String, password: String): String? {
//        return try {
//        val response = client.post("$baseUrl/login") {
//            contentType(ContentType.Application.Json)
//            setBody(mapOf("login" to login, "password" to password))
//        }
//        return if (response.status == HttpStatusCode.OK) {
//            response.bodyAsText()
//        } else {
//            android.util.Log.e("KtorAuth", "Ошибка входа. Статус: ${response.status}, Тело: ${response.bodyAsText()}")
//            null
//        }
//        } catch (e: Exception) {
//            // Вот здесь появится реальная причина!
//            android.util.Log.e("KtorAuth", "Запрос упал с ошибкой: ${e.message}", e)
//            null
//        }
//    }
//
//    suspend fun getTestOnServer(): Boolean{
//        return client.get("$baseUrl/test").body()
//    }
//
//    fun close() {
//        client.close()
//    }
//}