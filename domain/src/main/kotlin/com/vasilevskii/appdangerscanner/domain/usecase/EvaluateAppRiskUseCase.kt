package com.vasilevskii.appdangerscanner.domain.usecase

import com.vasilevskii.appdangerscanner.core.model.AppInfoDetails
import com.vasilevskii.appdangerscanner.core.domain.RiskResult
import com.vasilevskii.appdangerscanner.domain.engine.RiskEngine

class EvaluateAppRiskUseCase(private val engine: RiskEngine) {
    fun execute(appInfoDetails: AppInfoDetails): RiskResult =
        engine.evaluate(appInfoDetails)
}