package com.vasilevskii.appdangerscanner.data.source.repository

import com.vasilevskii.appdangerscanner.data.source.local.AppsLocalDataSource
import com.vasilevskii.appdangerscanner.core.model.AppInfo
import com.vasilevskii.appdangerscanner.domain.repository.AppsRepository
import jakarta.inject.Inject
import kotlinx.coroutines.flow.Flow

class AppsRepositoryImpl @Inject constructor(
    private val localDataSource: AppsLocalDataSource
) : AppsRepository {

    override fun getInstalledApps(): Flow<List<AppInfo>> {
        return localDataSource.getInstalledApps()
    }
}