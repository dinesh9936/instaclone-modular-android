package com.ramasofts.feature_feed.di

import com.ramasofts.feature_feed.data.FeedRepository
import com.ramasofts.core_network.api.ApiService
import com.ramasofts.core_database.dao.PostDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ViewModelComponent

@Module
@InstallIn(ViewModelComponent::class)
object FeedModule {

    @Provides
    fun provideFeedRepository(
        api: ApiService,
        dao: PostDao
    ): FeedRepository = FeedRepository(api, dao)
}