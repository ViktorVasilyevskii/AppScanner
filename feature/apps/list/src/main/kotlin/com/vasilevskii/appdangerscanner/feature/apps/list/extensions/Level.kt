package com.vasilevskii.appdangerscanner.feature.apps.list.extensions

import androidx.compose.ui.graphics.Color
import com.vasilevskii.appdangerscanner.core.designsystem.theme.AppLevelColors
import com.vasilevskii.appdangerscanner.core.domain.Level

fun Level.toColor(): Color = when(this) {
    Level.NONE,
    Level.SAFE -> AppLevelColors.None
    Level.LOW -> AppLevelColors.Low
    Level.MEDIUM -> AppLevelColors.Medium
    Level.HIGH -> AppLevelColors.High
    Level.CRITICAL -> AppLevelColors.Critical
}