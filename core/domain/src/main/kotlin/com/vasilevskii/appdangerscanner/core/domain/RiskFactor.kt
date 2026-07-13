package com.vasilevskii.appdangerscanner.core.domain

data class RiskFactor(
    val id: RiskId,
    val dangerPermission: Permission? = null,
    val category: RiskCategory,
    val probability: Double, //0.0 - 1.0
    val impact: ImpactLevel,
    val explanation: String? = null,
) {
    fun effectiveRisk(): Double {
        return probability * impact.severity.toWeight()
    }
}