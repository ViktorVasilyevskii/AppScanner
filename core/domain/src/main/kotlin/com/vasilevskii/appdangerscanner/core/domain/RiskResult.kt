package com.vasilevskii.appdangerscanner.core.domain

data class RiskResult(
    val probability: Double,
    val level: RiskLevel,
    val factors: List<RiskFactor>
)