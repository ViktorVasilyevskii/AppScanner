package com.vasilevskii.appdangerscanner.domain.rules

import com.vasilevskii.appdangerscanner.core.model.AppInfoDetails
import com.vasilevskii.appdangerscanner.core.domain.ImpactType
import com.vasilevskii.appdangerscanner.core.domain.Severity
import com.vasilevskii.appdangerscanner.core.domain.ImpactLevel
import com.vasilevskii.appdangerscanner.core.domain.RiskCategory
import com.vasilevskii.appdangerscanner.core.domain.RiskFactor
import com.vasilevskii.appdangerscanner.core.domain.RiskId

class UiAbuseRule : RiskRule {

    override fun evaluate(appInfoDetails: AppInfoDetails): List<RiskFactor> {
        val perms = appInfoDetails.permissions?.toSet() ?: emptySet()
        val risks = mutableListOf<RiskFactor>()

        val hasAccessibility    = "BIND_ACCESSIBILITY_SERVICE" in perms
        val hasOverlay = "SYSTEM_ALERT_WINDOW" in perms
        val hasSms     = listOf("READ_SMS", "RECEIVE_SMS", "SEND_SMS").any { it in perms }
        val hasCallLog = "READ_CALL_LOG" in perms
        val hasBoot    = "RECEIVE_BOOT_COMPLETED" in perms
        val hasInstall = "REQUEST_INSTALL_PACKAGES" in perms
        val hasCamera  = "CAMERA" in perms || "RECORD_AUDIO" in perms

        if (hasAccessibility) {
            if (hasOverlay) {
                risks += critical(RiskId.ACCESSIBILITY_OVERLAY_PHISHING)
            }
            if (hasSms) {
                risks += critical(RiskId.ACCESSIBILITY_OTP_INTERCEPTION)
            }
            if (hasCallLog) {
                risks += high(RiskId.ACCESSIBILITY_CALL_LOG_ABUSE)
            }
            if (hasCamera) {
                risks += high(RiskId.ACCESSIBILITY_MEDIA_SPYING)
            }
            if (hasBoot) {
                risks += high(RiskId.ACCESSIBILITY_PERSISTENCE)
            }
            if (hasInstall) {
                risks += critical(RiskId.ACCESSIBILITY_APP_INSTALL_ABUSE)
            }
        }

        return risks
    }

    private fun critical(id: RiskId) = RiskFactor(
        id = id,
        category = RiskCategory.UI_ABUSE,
        probability = 0.9,
        impact = ImpactLevel(
            severity = Severity.CRITICAL
        ),
    )

    private fun high(id: RiskId) = RiskFactor(
        id = id,
        category = RiskCategory.UI_ABUSE,
        probability = 0.7,
        impact = ImpactLevel(
            severity = Severity.HIGH
        ),
    )
}