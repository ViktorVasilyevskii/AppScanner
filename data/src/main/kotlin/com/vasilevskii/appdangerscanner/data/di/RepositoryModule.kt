package com.vasilevskii.appdangerscanner.data.di

import com.vasilevskii.appdangerscanner.data.source.repository.AppInfoCollectorRepository
import com.vasilevskii.appdangerscanner.domain.repository.AppInfoRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindAppInfoRepository(
        impl: AppInfoCollectorRepository
    ): AppInfoRepository
}