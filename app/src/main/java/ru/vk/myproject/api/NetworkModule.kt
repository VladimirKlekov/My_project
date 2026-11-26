package ru.vk.myproject.api

import android.content.Context
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import ru.vk.myproject.repository.server.ServerRepositoryImpl
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {

    @Provides
    @Singleton
    fun provideOkHttpClient(): OkHttpClient = OkHttpClient.Builder().build()

    @Provides
    @Singleton
    fun provideApiClient(
        @ApplicationContext context: Context,
        client: OkHttpClient
    ): ApiClient = ApiClient(context, client, port = 8080)

    @Provides
    @Singleton
    fun provideRepository(
        apiClient: ApiClient,
        @ApplicationContext context: Context
    ): ServerRepositoryImpl =
        ServerRepositoryImpl(apiClient, context)
}