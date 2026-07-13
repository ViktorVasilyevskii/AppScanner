package com.vasilevskii.appdangerscanner.domain.repository

import com.vasilevskii.appdangerscanner.core.model.AppInfo
import kotlinx.coroutines.flow.Flow

interface AppsRepository {
    fun getInstalledApps(): Flow<List<AppInfo>>
}