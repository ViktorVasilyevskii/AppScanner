package com.vasilevskii.appdangerscanner.data.di

import android.content.Context
import com.vasilevskii.appdangerscanner.data.source.local.AppsLocalDataSource
import com.vasilevskii.appdangerscanner.data.source.repository.AppsRepositoryImpl
import com.vasilevskii.appdangerscanner.domain.repository.AppsRepository
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class DataModule {

    @Binds
    @Singleton
    abstract fun bindAppsRepository(impl: AppsRepositoryImpl): AppsRepository

    companion object {
        @Provides
        @Singleton
        fun provideLocalDataSource(
            @ApplicationContext context: Context
        ): AppsLocalDataSource = AppsLocalDataSource(context)
    }
}