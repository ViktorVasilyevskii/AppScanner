package com.vasilevskii.appdangerscanner.feature.apps.details.extensions

import androidx.annotation.StringRes
import com.vasilevskii.appdangerscanner.core.domain.RiskCategory
import com.vasilevskii.appdangerscanner.feature.apps.details.R

@StringRes
fun RiskCategory.titleRes(): Int = when(this) {
    RiskCategory.INSTALLATION -> R.string.risk_installation_title
    RiskCategory.SYSTEM_CONFIGURATION -> R.string.risk_system_configuration_title
    RiskCategory.PERMISSIONS -> R.string.risk_permissions_title
    RiskCategory.UI_ABUSE -> R.string.risk_ui_abuse_title
}

@StringRes
fun RiskCategory.descriptionRes(): Int = when(this) {
    RiskCategory.INSTALLATION -> R.string.risk_installation_description
    RiskCategory.SYSTEM_CONFIGURATION -> R.string.risk_system_configuration_description
    RiskCategory.PERMISSIONS -> R.string.risk_permissions_description
    RiskCategory.UI_ABUSE -> R.string.risk_ui_abuse_description
}