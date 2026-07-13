package com.vasilevskii.appdangerscanner.domain.rules

import com.vasilevskii.appdangerscanner.core.model.AppInfoDetails
import com.vasilevskii.appdangerscanner.core.domain.ImpactLevel
import com.vasilevskii.appdangerscanner.core.domain.ImpactType
import com.vasilevskii.appdangerscanner.core.domain.RiskCategory
import com.vasilevskii.appdangerscanner.core.domain.RiskFactor
import com.vasilevskii.appdangerscanner.core.domain.RiskId
import com.vasilevskii.appdangerscanner.core.domain.Severity

class AccessibilityRule : RiskRule {

    override fun evaluate(appInfoDetails: AppInfoDetails): List<RiskFactor> {
        val permissions = appInfoDetails.permissions ?: return emptyList()

        if (!permissions.contains("BIND_ACCESSIBILITY_SERVICE")) return emptyList()

        return listOf(
            RiskFactor(
                id = RiskId.ACCESSIBILITY_SERVICE,
                category = RiskCategory.PERMISSIONS,
                probability = 0.75,
                impact = ImpactLevel(
                    severity = Severity.HIGH
                ),
            )
        )
    }
}