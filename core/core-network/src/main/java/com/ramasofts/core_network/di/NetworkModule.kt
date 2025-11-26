package com.ramasofts.core_network.di

import com.ramasofts.core_network.api.ApiService
import com.ramasofts.core_network.api.RetrofitClient
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {

    private const val BASE_URL = "https://jsonplaceholder.typicode.com/"   // You can replace later

    @Provides
    @Singleton
    fun provideRetrofit(): Retrofit {
        return RetrofitClient.create(BASE_URL)
    }

    @Provides
    @Singleton
    fun provideApiService(retrofit: Retrofit): ApiService {
        return retrofit.create(ApiService::class.java)
    }
}