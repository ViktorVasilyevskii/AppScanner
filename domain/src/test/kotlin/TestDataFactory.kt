import com.vasilevskii.appdangerscanner.core.model.AppInfoDetails

object TestDataFactory {

    fun appInfoDetails(
        packageName: String = "com.test.app",
        appName: String = "Test App",
        versionName: String? = "1.0",
        versionCode: Long? = 1,
        installer: String? = null,
        permissions: List<String>? = emptyList(),
        dangerousPermissionsCount: Int = 0,
        hasAccessibility: Boolean = false,
        debuggable: Boolean = false
    ): AppInfoDetails {
        return AppInfoDetails(
            packageName = packageName,
            appName = appName,
            versionName = versionName,
            versionCode = versionCode,
            installTime = 0,
            updateTime = 0,
            targetSdkVersion = 33,
            installer = installer,
            isSystemApp = false,
            permissions = permissions,
            dangerousPermissionsCount = dangerousPermissionsCount,
            hasAccessibility = hasAccessibility,
            debuggable = debuggable
        )
    }
}