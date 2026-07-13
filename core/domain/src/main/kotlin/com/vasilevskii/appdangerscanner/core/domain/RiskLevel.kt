package com.vasilevskii.appdangerscanner.core.domain

typealias RiskLevel = Level

fun mapProbabilityToLevel(probability: Double): RiskLevel = when {
    probability >= 0.8 -> RiskLevel.CRITICAL
    probability >= 0.6 -> RiskLevel.HIGH
    probability >= 0.35 -> RiskLevel.MEDIUM
    probability >= 0.15 -> RiskLevel.LOW
    else -> RiskLevel.SAFE
}