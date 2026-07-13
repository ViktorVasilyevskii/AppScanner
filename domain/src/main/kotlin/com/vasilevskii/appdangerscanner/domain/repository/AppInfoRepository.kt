package com.vasilevskii.appdangerscanner.domain.repository

import com.vasilevskii.appdangerscanner.core.model.AppInfo
import com.vasilevskii.appdangerscanner.core.model.AppInfoDetails

interface AppInfoRepository {
    suspend fun getApps(listInstalledApps: List<AppInfo>): List<AppInfoDetails>
    suspend fun getAppDetails(packageName: String): AppInfoDetails
}