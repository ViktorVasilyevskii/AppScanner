package com.vasilevskii.appdangerscanner.domain.rules

interface RulesProvider {
    fun getRules(): List<RiskRule>
}