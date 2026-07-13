package com.vasilevskii.appdangerscanner.feature.apps.risk

import com.vasilevskii.appdangerscanner.domain.rules.AccessibilityRule
import com.vasilevskii.appdangerscanner.domain.rules.CombinationPermissionsRule
import com.vasilevskii.appdangerscanner.domain.rules.DangerousPermissionsRule
import com.vasilevskii.appdangerscanner.domain.rules.DebuggableRule
import com.vasilevskii.appdangerscanner.domain.rules.OldSdkRule
import com.vasilevskii.appdangerscanner.domain.rules.PackageInstallerRule
import com.vasilevskii.appdangerscanner.domain.rules.RiskRule
import com.vasilevskii.appdangerscanner.domain.rules.RulesProvider
import com.vasilevskii.appdangerscanner.domain.rules.UiAbuseRule
import com.vasilevskii.appdangerscanner.domain.rules.SideloadedRule
import javax.inject.Inject

class DefaultRulesProvider @Inject constructor(): RulesProvider {
    override fun getRules(): List<RiskRule> = listOf(
        SideloadedRule(),
        DebuggableRule(),
        OldSdkRule(),
        DangerousPermissionsRule(),
        UiAbuseRule(),
        AccessibilityRule(),
        PackageInstallerRule(),
        CombinationPermissionsRule()
    )
}