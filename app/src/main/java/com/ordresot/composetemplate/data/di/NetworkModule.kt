package com.ordresot.composetemplate.data.di

import com.google.gson.GsonBuilder
import com.ordresot.composetemplate.data.network.APIService
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {

    @Provides
    fun provideRetrofit(): Retrofit = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .addConverterFactory(
            GsonConverterFactory.create(
                GsonBuilder().serializeNulls().create()
            )
        )
        .build()

    @Provides
    fun provideAPIService(
        retrofit: Retrofit,
    ): APIService = retrofit.create(APIService::class.java)

    private const val BASE_URL = ""
}