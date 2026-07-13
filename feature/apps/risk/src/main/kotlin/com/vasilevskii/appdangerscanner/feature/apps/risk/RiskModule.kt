package com.vasilevskii.appdangerscanner.feature.apps.risk

import com.vasilevskii.appdangerscanner.domain.engine.RiskEngine
import com.vasilevskii.appdangerscanner.domain.rules.RulesProvider
import com.vasilevskii.appdangerscanner.domain.usecase.EvaluateAppRiskUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RiskModule {

    @Provides
    @Singleton
    fun provideRiskEngine(rulesProvider: RulesProvider): RiskEngine =
        RiskEngine(rulesProvider)

    @Provides
    @Singleton
    fun provideEvaluateAppRiskUseCase(engine: RiskEngine): EvaluateAppRiskUseCase =
        EvaluateAppRiskUseCase(engine)

    @Provides
    @Singleton
    fun provideRulesProvider(): RulesProvider = DefaultRulesProvider()
}