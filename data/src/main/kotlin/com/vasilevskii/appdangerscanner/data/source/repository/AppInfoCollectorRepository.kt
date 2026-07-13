package com.vasilevskii.appdangerscanner.data.source.repository

import com.vasilevskii.appdangerscanner.core.model.AppInfo
import com.vasilevskii.appdangerscanner.core.model.AppInfoDetails
import com.vasilevskii.appdangerscanner.data.source.collector.AppInfoCollector
import com.vasilevskii.appdangerscanner.domain.repository.AppInfoRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AppInfoCollectorRepository @Inject constructor(
    private val collector: AppInfoCollector
) : AppInfoRepository {

    override suspend fun getApps(listInstalledApps: List<AppInfo>): List<AppInfoDetails> = withContext(Dispatchers.IO) {
        listInstalledApps.map { app ->
            collector.appInfoFull(app.packageName)
        }
    }

    override suspend fun getAppDetails(packageName: String): AppInfoDetails =  withContext(Dispatchers.IO) {
        collector.appInfoFull(packageName)
    }
}