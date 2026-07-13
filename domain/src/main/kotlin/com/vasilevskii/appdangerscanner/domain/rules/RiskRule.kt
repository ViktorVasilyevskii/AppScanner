package com.vasilevskii.appdangerscanner.domain.rules

import com.vasilevskii.appdangerscanner.core.model.AppInfoDetails
import com.vasilevskii.appdangerscanner.core.domain.RiskFactor

interface RiskRule {
    fun evaluate(appInfoDetails: AppInfoDetails): List<RiskFactor>
}