package com.vasilevskii.appdangerscanner.domain.rules

import com.vasilevskii.appdangerscanner.core.model.AppInfoDetails
import com.vasilevskii.appdangerscanner.core.domain.ImpactType
import com.vasilevskii.appdangerscanner.core.domain.Severity
import com.vasilevskii.appdangerscanner.core.domain.ImpactLevel
import com.vasilevskii.appdangerscanner.core.domain.RiskCategory
import com.vasilevskii.appdangerscanner.core.domain.RiskFactor
import com.vasilevskii.appdangerscanner.core.domain.RiskId

class PackageInstallerRule: RiskRule {

    override fun evaluate(appInfoDetails: AppInfoDetails): List<RiskFactor> {
        val perms = appInfoDetails.permissions ?: emptyList()
        if ("REQUEST_INSTALL_PACKAGES" !in perms) return emptyList()

        return listOf(
            RiskFactor(
                id = RiskId.DROPPER_INSTALL,
                category = RiskCategory.INSTALLATION,
                probability = 0.70,
                impact = ImpactLevel(
                    severity = Severity.HIGH
                ),
            )
        )
    }
}