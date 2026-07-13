package com.vasilevskii.appdangerscanner.domain.rules

import com.vasilevskii.appdangerscanner.core.model.AppInfoDetails
import com.vasilevskii.appdangerscanner.core.domain.ImpactLevel
import com.vasilevskii.appdangerscanner.core.domain.ImpactType
import com.vasilevskii.appdangerscanner.core.domain.RiskCategory
import com.vasilevskii.appdangerscanner.core.domain.RiskFactor
import com.vasilevskii.appdangerscanner.core.domain.RiskId
import com.vasilevskii.appdangerscanner.core.domain.Severity

class CombinationPermissionsRule : RiskRule {

    override fun evaluate(appInfoDetails: AppInfoDetails): List<RiskFactor> {
        val permissions = appInfoDetails.permissions ?: return emptyList()
        val riskFactors = mutableListOf<RiskFactor>()

        val hasOverlay = permissions.contains("android.permission.SYSTEM_ALERT_WINDOW")
        val hasAccessibility = permissions.contains("android.permission.BIND_ACCESSIBILITY_SERVICE")
        val hasNotification = permissions.contains("android.permission.BIND_NOTIFICATION_LISTENER_SERVICE")
        val hasFullScreenIntent = permissions.contains("android.permission.USE_FULL_SCREEN_INTENT")
        val hasSmsSend = permissions.contains("android.permission.SEND_SMS")
        val hasSmsRead = permissions.contains("android.permission.READ_SMS") || permissions.contains("android.permission.RECEIVE_SMS")
        val hasBoot = permissions.contains("android.permission.RECEIVE_BOOT_COMPLETED")
        val hasQueryAll = permissions.contains("android.permission.QUERY_ALL_PACKAGES")
        val hasInstallPackages = permissions.contains("android.permission.REQUEST_INSTALL_PACKAGES")
        val hasManageStorage = permissions.contains("android.permission.MANAGE_EXTERNAL_STORAGE")
        val hasVpn = permissions.contains("android.permission.BIND_VPN_SERVICE")

        if (hasAccessibility && (hasOverlay || hasNotification || hasFullScreenIntent)) {
            riskFactors += riskFactor(
                id = RiskId.ACCESSIBILITY_PLUS,
                probability = 0.98,
            )
        }

        if (hasAccessibility && hasSmsRead) {
            riskFactors += riskFactor(
                id = RiskId.ACCESS_SMS_OTP_BYPASS,
                probability = 0.93,
            )
        }

        if (hasAccessibility && hasNotification) {
            riskFactors += riskFactor(
                id = RiskId.ACCESS_NOTIFICATIONS_ABUSE,
                probability = 0.91,
            )
        }

        if (hasSmsSend && (hasAccessibility || hasNotification || hasBoot)) {
            riskFactors += riskFactor(
                id = RiskId.SMS_BOOT_TROJAN_PATTERN,
                probability = 0.89,
            )
        }

        if (hasAccessibility && hasVpn) {
            riskFactors += riskFactor(
                id = RiskId.ACCESS_VPN_TRAFFIC,
                probability = 0.87,
            )
        }

        if (hasInstallPackages && hasQueryAll && hasAccessibility) {
            riskFactors += riskFactor(
                id = RiskId.INSTALLER,
                probability = 0.94,
            )
        }

        if (hasManageStorage && (hasSmsRead || hasAccessibility)) {
            riskFactors += riskFactor(
                id = RiskId.STORAGE_SMS_FILE,
                probability = 0.85,
            )
        }

        return riskFactors
    }

    private fun riskFactor(
        id: RiskId,
        probability: Double,
        severity: Severity = Severity.CRITICAL,
    ): RiskFactor {
        return RiskFactor(
            id = id,
            category = RiskCategory.PERMISSIONS,
            probability = probability,
            impact = ImpactLevel(
                severity = severity
            )
        )
    }
}