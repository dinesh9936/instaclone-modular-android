package com.ramasofts.feature_profile.di

import com.ramasofts.core_network.api.ApiService
import com.ramasofts.feature_profile.data.ProfileRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ViewModelComponent

@Module
@InstallIn(ViewModelComponent::class)
object ProfileModule {

    @Provides
    fun provideProfileRepository(api: ApiService): ProfileRepository {
        return ProfileRepository(api)
    }
}