package com.ramasofts.feature_upload.di

import com.ramasofts.core_network.api.ApiService
import com.ramasofts.feature_upload.data.UploadRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ViewModelComponent

@Module
@InstallIn(ViewModelComponent::class)
object UploadModule {

    @Provides
    fun provideUploadRepository(api: ApiService): UploadRepository {
        return UploadRepository(api)
    }
}
