package com.vasilevskii.appdangerscanner.domain.engine

import com.vasilevskii.appdangerscanner.core.domain.RiskResult
import com.vasilevskii.appdangerscanner.core.domain.RiskFactor
import com.vasilevskii.appdangerscanner.core.domain.RiskLevel
import com.vasilevskii.appdangerscanner.core.domain.mapProbabilityToLevel
import com.vasilevskii.appdangerscanner.core.model.AppInfoDetails
import com.vasilevskii.appdangerscanner.domain.rules.RiskRule
import com.vasilevskii.appdangerscanner.domain.rules.RulesProvider
import kotlin.collections.flatMap

class RiskEngine(
    private val rulesProvider: RulesProvider
) {
    private val rules: List<RiskRule> by lazy { rulesProvider.getRules() }

    fun evaluate(appInfoDetails: AppInfoDetails): RiskResult {

        val factors: List<RiskFactor> = rules.flatMap { it.evaluate(appInfoDetails) }

        if (factors.isEmpty()) {
            return RiskResult(0.0, RiskLevel.SAFE, emptyList())
        }

        val totalProbability = factors.maxOfOrNull { it.effectiveRisk() } ?: 0.0

        return RiskResult(
            probability = totalProbability,
            level = mapProbabilityToLevel(totalProbability),
            factors = factors
        )
    }
}