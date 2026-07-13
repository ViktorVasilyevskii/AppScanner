package com.vasilevskii.appdangerscanner.core.model

data class AppInfoDetails(
    val packageName: String,
    val appName: String,
    val versionName: String?,
    val versionCode: Long?,
    val installTime: Long = 0,
    val updateTime: Long = 0,
    val targetSdkVersion: Int = 0,
    val installer: String? = null,
    val isSystemApp: Boolean = false,
    val permissions: List<String>? = null,
    val dangerousPermissionsCount: Int = 0,
    val hasAccessibility: Boolean = false,
    val debuggable: Boolean = false,
)
