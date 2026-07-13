package com.vasilevskii.appdangerscanner.ui.model

import android.graphics.drawable.Drawable
import androidx.compose.runtime.Immutable
import com.vasilevskii.appdangerscanner.core.model.AppInfoDetails
import com.vasilevskii.appdangerscanner.core.domain.RiskResult

@Immutable
data class AppInfoDetailsWithIcon(
    val appInfoDetails: AppInfoDetails,
    val icon: Drawable? = null,
    val riskResult: RiskResult? = null
)
