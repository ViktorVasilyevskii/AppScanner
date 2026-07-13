package com.vasilevskii.appdangerscanner.data.source.local

import android.content.Context
import android.content.pm.PackageInfo
import android.content.pm.PackageManager
import android.os.Build
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import com.vasilevskii.appdangerscanner.core.model.AppInfo
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class AppsLocalDataSource @Inject constructor(
    @param:ApplicationContext private val context: Context
) {

    fun getInstalledApps(): Flow<List<AppInfo>> = flow {
        val packageManager = context.packageManager

        val appPackages = installedPackagesCompat(
            packageManager,
            PackageManager.GET_PERMISSIONS
        )

        val result = appPackages.mapNotNull { packageInfo ->
            AppInfo(
                packageName = packageInfo.packageName,
            )
        }
        emit(result)
    }.flowOn(Dispatchers.IO)

    fun installedPackagesCompat(
        packageManager: PackageManager,
        flags: Int
    ): List<PackageInfo> =
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            packageManager.getInstalledPackages(
                PackageManager.PackageInfoFlags.of(flags.toLong())
            )
        } else {
            @Suppress("DEPRECATION")
            packageManager.getInstalledPackages(flags)
        }
}
