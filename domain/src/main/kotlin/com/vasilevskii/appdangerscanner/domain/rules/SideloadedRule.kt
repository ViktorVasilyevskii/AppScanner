package com.vasilevskii.appdangerscanner.domain.rules

import com.vasilevskii.appdangerscanner.core.model.AppInfoDetails
import com.vasilevskii.appdangerscanner.core.domain.ImpactType
import com.vasilevskii.appdangerscanner.core.domain.Severity
import com.vasilevskii.appdangerscanner.core.domain.ImpactLevel
import com.vasilevskii.appdangerscanner.core.domain.RiskCategory
import com.vasilevskii.appdangerscanner.core.domain.RiskFactor
import com.vasilevskii.appdangerscanner.core.domain.RiskId

class SideloadedRule : RiskRule {

    override fun evaluate(appInfoDetails: AppInfoDetails): List<RiskFactor> {
        return if (!appInfoDetails.isSystemApp && appInfoDetails.installer == null) {
            listOf(
                RiskFactor(
                    id = RiskId.NULL_INSTALLER,
                    category = RiskCategory.INSTALLATION,
                    probability = 0.35,
                    impact = ImpactLevel(
                        severity = Severity.MEDIUM
                    ),
                )
            )
        } else emptyList()
    }
}