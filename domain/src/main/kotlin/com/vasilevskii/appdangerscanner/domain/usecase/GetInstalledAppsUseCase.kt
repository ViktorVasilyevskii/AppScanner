package com.vasilevskii.appdangerscanner.domain.usecase

import com.vasilevskii.appdangerscanner.core.model.AppInfo
import com.vasilevskii.appdangerscanner.domain.repository.AppsRepository
import kotlinx.coroutines.flow.Flow

class GetInstalledAppsUseCase(
    private val repository: AppsRepository
) {
    operator fun invoke(): Flow<List<AppInfo>> = repository.getInstalledApps()
}