package com.vasilevskii.appdangerscanner.core.ui_model

import com.vasilevskii.appdangerscanner.core.domain.RiskCategory
import com.vasilevskii.appdangerscanner.core.domain.RiskFactor

data class RiskFactorGroup(
    val category: RiskCategory,
    val factors: List<RiskFactor>
)