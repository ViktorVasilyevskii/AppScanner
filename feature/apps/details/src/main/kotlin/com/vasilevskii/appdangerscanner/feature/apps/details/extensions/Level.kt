package com.vasilevskii.appdangerscanner.feature.apps.details.extensions

import androidx.annotation.StringRes
import com.vasilevskii.appdangerscanner.feature.apps.details.R
import androidx.compose.ui.graphics.Color
import com.vasilevskii.appdangerscanner.core.designsystem.theme.AppLevelColors
import com.vasilevskii.appdangerscanner.core.domain.Level

@StringRes
fun Level.titleRes(): Int = when (this) {
    Level.NONE -> R.string.risk_none
    Level.SAFE -> R.string.risk_safe
    Level.LOW -> R.string.risk_low
    Level.MEDIUM -> R.string.risk_medium
    Level.HIGH -> R.string.risk_high
    Level.CRITICAL -> R.string.risk_critical
}

fun Level.toColor(): Color = when(this) {
    Level.NONE -> AppLevelColors.None
    Level.SAFE -> AppLevelColors.Safe
    Level.LOW -> AppLevelColors.Low
    Level.MEDIUM -> AppLevelColors.Medium
    Level.HIGH -> AppLevelColors.High
    Level.CRITICAL -> AppLevelColors.Critical
}