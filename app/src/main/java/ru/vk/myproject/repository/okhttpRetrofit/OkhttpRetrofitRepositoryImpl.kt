package ru.vk.myproject.repository.okhttpRetrofit

import android.content.Context
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.Cache
import okhttp3.OkHttpClient
import okhttp3.Request
import retrofit2.Retrofit
import ru.vk.myproject.api.HelloWorldApi
import ru.vk.myproject.interfeses.okhttpRetrofit.OkhttpRetrofitRepository
import javax.inject.Inject
import javax.inject.Singleton
import java.io.File
import java.io.IOException
import ru.vk.myproject.dto.OkHttpClientTest

@Singleton
class OkhttpRetrofitRepositoryImpl @Inject constructor(
    @ApplicationContext private val context: Context
) : OkhttpRetrofitRepository {
    private lateinit var test: OkHttpClientTest


    override suspend fun createOkHttpClient(): Result<OkHttpClientTest> =
        withContext(Dispatchers.IO) {
            try {
                val cacheSize = 10L * 1024 * 1024 // 10 МБ
                val cache = Cache(File(context.cacheDir, "http_cache"), cacheSize)

                val client = OkHttpClient.Builder()
                    .cache(cache)
                    .build()

                val request = Request.Builder()
                    .url("https://publicobject.com/helloworld.txt")
                    .addHeader("Authorization", "Bearer 123")
                    .build()

                client.newCall(request).execute().use { response ->
                    if (!response.isSuccessful) {
                        throw IOException(
                            "Запрос к серверу не был успешен:" +
                                    " ${response.code} ${response.message}"
                        )
                    }

                    response.body

                    val urlIterator = cache.urls()
                    while (urlIterator.hasNext()) {
                        val url = urlIterator.next()
                        val nameClientDto = "Наименование клиента:\n $client"
                        val requestDto = "Запрос:\n $request"
                        val headerAuthorizationDto =
                            "Отправленный заголовок: \n${request.header("Authorization")}"
                        val headerServerDto = "Сервер: \n${response.header("Server")}"
                        val responseCodeDto = "Код от сервера: \n${response.code}"
                        val responseMessageDto = "Сообщение от сервера: \n${response.message}"
                        val responseString = response.body.string()
                        val responseBodyDto = "Тело запроса:\n $responseString"
                        val cacheResponseDto = "КЭШ:\n ${response.cacheResponse}"
                        val networkResponseDto = "СЕТЬ:\n ${response.networkResponse}"
                        val cacheHitCountDto = "Всего запросов:\n ${cache.requestCount()}"
                        val cacheSizeDto = "OkHttpCache Занято байт:\n ${cache.size()}"
                        val cacheUrlDto = "OkHttpCache В кэше лежит:\n $url"

                        test = OkHttpClientTest(
                            nameClient = nameClientDto,
                            request = requestDto,
                            headerAuthorization = headerAuthorizationDto,
                            headerServer = headerServerDto,
                            responseCode = responseCodeDto,
                            responseMessage = responseMessageDto,
                            responseBody = responseBodyDto,
                            cacheResponse = cacheResponseDto,
                            networkResponse = networkResponseDto,
                            cacheHitCount = cacheHitCountDto,
                            cacheSize = cacheSizeDto,
                            cacheUrl = cacheUrlDto
                        )

                    }
                    Result.success(test)

                }
            } catch (e: Exception) {
                Result.failure(e)

            }
        }

    override suspend fun createOkHttpClientRetrofit(): Result<String> =
        withContext(Dispatchers.IO) {
            try {
                val retrofitClient = OkHttpClient.Builder()
                    .build()
                val retrofit = Retrofit.Builder()
                    .baseUrl("https://publicobject.com/") // Обязательно с '/' на конце!
                    .client(retrofitClient)
                    .build() // GsonConverterFactory не нужен, если читаем обычный текст

                val api = retrofit.create(HelloWorldApi::class.java)
                val text = api.getHelloWorld().string()
                Result.success(text)
            } catch (e: Exception) {
                Result.failure(e)

            }
        }


}