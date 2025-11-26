package com.ramasofts.feature_auth.di

import com.ramasofts.feature_auth.data.AuthRepository
import com.ramasofts.core_network.api.ApiService
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ViewModelComponent

@Module
@InstallIn(ViewModelComponent::class)
object AuthModule {

    @Provides
    fun provideAuthRepo(api: ApiService): AuthRepository {
        return AuthRepository(api)
    }
}