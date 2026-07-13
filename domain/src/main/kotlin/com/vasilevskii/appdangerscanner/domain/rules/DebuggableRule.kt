package com.vasilevskii.appdangerscanner.domain.rules

import com.vasilevskii.appdangerscanner.core.model.AppInfoDetails
import com.vasilevskii.appdangerscanner.core.domain.ImpactType
import com.vasilevskii.appdangerscanner.core.domain.Severity
import com.vasilevskii.appdangerscanner.core.domain.ImpactLevel
import com.vasilevskii.appdangerscanner.core.domain.RiskCategory
import com.vasilevskii.appdangerscanner.core.domain.RiskFactor
import com.vasilevskii.appdangerscanner.core.domain.RiskId

class DebuggableRule : RiskRule {

    override fun evaluate(appInfoDetails: AppInfoDetails): List<RiskFactor> {
        return if (appInfoDetails.debuggable) {
            listOf(
                RiskFactor(
                    id = RiskId.DEBUGGABLE,
                    category = RiskCategory.SYSTEM_CONFIGURATION,
                    probability = 0.95,
                    impact = ImpactLevel(
                        severity = Severity.CRITICAL
                    ),
                )
            )
        } else emptyList()
    }
}