package com.ramasofts.core_database.di


import android.content.Context
import androidx.room.Room
import com.ramasofts.core_database.InstaDatabase
import com.ramasofts.core_database.dao.PostDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Singleton
    @Provides
    fun provideDatabase(
        @ApplicationContext context: Context
    ): InstaDatabase {
        return Room.databaseBuilder(
            context,
            InstaDatabase::class.java,
            "insta_db"
        ).fallbackToDestructiveMigration()
            .build()
    }

    @Provides
    fun providePostDao(db: InstaDatabase): PostDao = db.postDao()
}