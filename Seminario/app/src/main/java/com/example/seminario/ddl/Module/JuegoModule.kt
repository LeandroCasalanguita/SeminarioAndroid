package com.example.seminario.ddl.Module

import com.example.seminario.ddl.Data.JuegoApi
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

private const val apiLink = "https://api.rawg.io/api/"
@Module
@InstallIn(SingletonComponent::class)
class JuegoModule {

    @Provides
    @Singleton
    fun provideRetrofit(): Retrofit =
        Retrofit.Builder()
            .baseUrl(apiLink)
            .addConverterFactory(GsonConverterFactory.create())
            .build()

    @Provides
    @Singleton
    fun provideJuegoApi(retrofit: Retrofit): JuegoApi =
        retrofit.create(JuegoApi::class.java)
}
