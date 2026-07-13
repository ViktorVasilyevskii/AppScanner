package com.vasilevskii.appdangerscanner.data.source.collector

import android.Manifest
import android.content.Context
import android.content.pm.ApplicationInfo
import android.content.pm.PackageInfo
import android.content.pm.PackageManager
import android.os.Build
import com.vasilevskii.appdangerscanner.core.model.AppInfoDetails
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AppInfoCollector @Inject constructor(
    @param:ApplicationContext private val context: Context
) {

    private val packageManager = context.packageManager

    private companion object {
        private val DANGEROUS_PERMISSIONS = setOf(
            Manifest.permission.SEND_SMS,
            Manifest.permission.READ_SMS,
            Manifest.permission.RECEIVE_SMS,
            Manifest.permission.READ_CONTACTS,
            Manifest.permission.WRITE_CONTACTS,
            Manifest.permission.CALL_PHONE,
            Manifest.permission.RECORD_AUDIO,
            Manifest.permission.CAMERA,
            Manifest.permission.ACCESS_FINE_LOCATION,
            Manifest.permission.ACCESS_COARSE_LOCATION,
            Manifest.permission.READ_EXTERNAL_STORAGE,
            Manifest.permission.WRITE_EXTERNAL_STORAGE
        )
    }

    fun appInfoFull(
        packageName: String,
    ) : AppInfoDetails {
        val packageInfo = packageInfo(packageName)
        val applicationInfo = packageInfo?.applicationInfo

        return AppInfoDetails(
            packageName = packageName,
            appName = applicationInfo?.let { packageManager.getApplicationLabel(applicationInfo).toString()} ?: "",
            versionName = packageInfo?.versionName,
            versionCode = versionCode(packageInfo),
            installTime = packageInfo?.firstInstallTime ?: 0,
            updateTime = packageInfo?.lastUpdateTime ?: 0,
            targetSdkVersion = applicationInfo?.targetSdkVersion ?: 0,
            installer = appInstallSource(packageName),
            isSystemApp = applicationInfo?.isSystemApp() ?: false,
            permissions = packageInfo?.requestedPermissions?.toList(),
            dangerousPermissionsCount = packageInfo?.countDangerousPermissions() ?: 0,
            hasAccessibility = hasPermission(
                permission = Manifest.permission.BIND_ACCESSIBILITY_SERVICE,
                packageName = packageName
            ),
            debuggable = applicationInfo?.isDebuggable() ?: false
            )
    }


    private fun packageInfo(packageName: String): PackageInfo? {
        return try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                packageManager.getPackageInfo(
                    packageName,
                    PackageManager.PackageInfoFlags.of(
                        PackageManager.GET_PERMISSIONS.toLong()
                    )
                )
            } else {
                @Suppress("DEPRECATION")
                packageManager.getPackageInfo(
                    packageName,
                    PackageManager.GET_PERMISSIONS
                )
            }
        } catch (e: Exception) {
            null
        }
    }

    private fun versionCode(packageInfo: PackageInfo?): Long? =
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
            packageInfo?.longVersionCode
        } else {
            @Suppress("DEPRECATION")
            packageInfo?.versionCode?.toLong()
        }

    fun appInstallSource(packageName: String): String? {

        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            try {
                val info = packageManager.getInstallSourceInfo(packageName)
                info.installingPackageName ?: info.initiatingPackageName ?: info.originatingPackageName
            } catch (e: Exception) {
                ""
            }
        } else {
            @Suppress("DEPRECATION")
            packageManager.getInstallerPackageName(packageName)
        }
    }

    private fun PackageInfo.countDangerousPermissions(): Int {
        return requestedPermissions
            ?.count { it in DANGEROUS_PERMISSIONS }
            ?: 0
    }

    private fun hasPermission(permission: String, packageName: String): Boolean =
        packageManager.checkPermission(permission, packageName) == PackageManager.PERMISSION_GRANTED


    private fun ApplicationInfo.isSystemApp(): Boolean {
        return flags and ApplicationInfo.FLAG_SYSTEM != 0 ||
                flags and ApplicationInfo.FLAG_UPDATED_SYSTEM_APP != 0
    }

    private fun ApplicationInfo.isDebuggable(): Boolean {
        return flags and ApplicationInfo.FLAG_DEBUGGABLE != 0
    }
}