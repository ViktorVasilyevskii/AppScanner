package com.vasilevskii.appdangerscanner.domain.rules

import com.vasilevskii.appdangerscanner.core.model.AppInfoDetails
import com.vasilevskii.appdangerscanner.core.domain.ImpactLevel
import com.vasilevskii.appdangerscanner.core.domain.ImpactType
import com.vasilevskii.appdangerscanner.core.domain.Permission
import com.vasilevskii.appdangerscanner.core.domain.RiskCategory
import com.vasilevskii.appdangerscanner.core.domain.RiskFactor
import com.vasilevskii.appdangerscanner.core.domain.RiskId
import com.vasilevskii.appdangerscanner.core.domain.Severity

class DangerousPermissionsRule : RiskRule {

    private val dangerousPermissions = mapOf(
        Permission.BIND_ACCESSIBILITY_SERVICE to Pair(0.95, Severity.CRITICAL),
        Permission.QUERY_ALL_PACKAGES      to Pair(0.85, Severity.CRITICAL),
        Permission.MANAGE_EXTERNAL_STORAGE to Pair(0.85, Severity.CRITICAL),
        Permission.SYSTEM_ALERT_WINDOW    to Pair(0.80, Severity.CRITICAL),
        Permission.RECEIVE_SMS            to Pair(0.70, Severity.CRITICAL),
        Permission.SEND_SMS               to Pair(0.65, Severity.CRITICAL),
        Permission.READ_SMS               to Pair(0.68, Severity.CRITICAL),

        Permission.REQUEST_INSTALL_PACKAGES to Pair(0.75, Severity.HIGH),
        Permission.READ_PHONE_STATE       to Pair(0.40, Severity.HIGH),
        Permission.PROCESS_OUTGOING_CALLS to Pair(0.55, Severity.HIGH),
        Permission.READ_CALL_LOG          to Pair(0.50, Severity.HIGH),
        Permission.CALL_PHONE             to Pair(0.45, Severity.HIGH),

        Permission.ACCESS_FINE_LOCATION    to Pair(0.25, Severity.MEDIUM),
        Permission.ACCESS_BACKGROUND_LOCATION to Pair(0.25, Severity.MEDIUM),
        Permission.RECEIVE_BOOT_COMPLETED  to Pair(0.40, Severity.MEDIUM),
        Permission.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS to Pair(0.50, Severity.MEDIUM),
        Permission.CAMERA                  to Pair(0.30, Severity.MEDIUM),
        Permission.RECORD_AUDIO            to Pair(0.35, Severity.MEDIUM),
        Permission.NEARBY_WIFI_DEVICES     to Pair(0.45, Severity.MEDIUM),
        Permission.BLUETOOTH_CONNECT       to Pair(0.30, Severity.MEDIUM),

        Permission.POST_NOTIFICATIONS      to Pair(0.20, Severity.LOW),
        Permission.READ_MEDIA_IMAGES       to Pair(0.25, Severity.LOW)
    )

    override fun evaluate(appInfoDetails: AppInfoDetails): List<RiskFactor> {
        val permissions = appInfoDetails.permissions ?: return emptyList()

        return permissions.mapNotNull { permission ->
            val onlyNamePermission = permission.substringAfterLast(".")
            Permission.entries.find { it.name == onlyNamePermission }?.let { dangerPermission ->
                dangerousPermissions[dangerPermission]?.let { (probability, severity) ->
                    RiskFactor(
                        id = RiskId.PERMISSION,
                        dangerPermission = dangerPermission,
                        category = RiskCategory.PERMISSIONS,
                        probability = probability,
                        impact = ImpactLevel(
                            severity = severity
                        ),
                    )
                }
            }
        }
    }
}