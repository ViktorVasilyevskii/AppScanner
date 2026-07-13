package com.vasilevskii.appdangerscanner.domain.rules

import com.vasilevskii.appdangerscanner.core.model.AppInfoDetails
import com.vasilevskii.appdangerscanner.core.domain.ImpactType
import com.vasilevskii.appdangerscanner.core.domain.Severity
import com.vasilevskii.appdangerscanner.core.domain.ImpactLevel
import com.vasilevskii.appdangerscanner.core.domain.RiskCategory
import com.vasilevskii.appdangerscanner.core.domain.RiskFactor
import com.vasilevskii.appdangerscanner.core.domain.RiskId

class OldSdkRule : RiskRule {

    override fun evaluate(appInfoDetails: AppInfoDetails): List<RiskFactor> {
        val severity = when {
            appInfoDetails.targetSdkVersion < 23 -> Severity.HIGH
            appInfoDetails.targetSdkVersion < 26 -> Severity.MEDIUM
            else -> return emptyList()
        }

        return listOf(
            RiskFactor(
                id = RiskId.OLD_SDK,
                category = RiskCategory.SYSTEM_CONFIGURATION,
                probability = 0.15,
                impact = ImpactLevel(
                    severity = severity
                ),
            )
        )
    }
}