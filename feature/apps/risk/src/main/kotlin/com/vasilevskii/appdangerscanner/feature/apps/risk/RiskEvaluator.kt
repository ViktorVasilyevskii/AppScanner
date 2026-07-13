package com.vasilevskii.appdangerscanner.feature.apps.risk

import com.vasilevskii.appdangerscanner.core.model.AppInfoDetails
import com.vasilevskii.appdangerscanner.domain.usecase.EvaluateAppRiskUseCase
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class RiskEvaluator @Inject constructor(
    private val evaluateAppRiskUseCase: EvaluateAppRiskUseCase
) {

    fun evaluateApp(appInfoDetails: AppInfoDetails) = evaluateAppRiskUseCase.execute(appInfoDetails)
}