package com.vasilevskii.appdangerscanner.core.ui_model

import android.graphics.drawable.Drawable
import com.vasilevskii.appdangerscanner.core.domain.RiskResult
import com.vasilevskii.appdangerscanner.core.model.AppInfoDetails

data class AppInfoDetailsWithIcon(
    val appInfoDetails: AppInfoDetails,
    val icon: Drawable? = null,
    val riskResult: RiskResult,
    val groups: List<RiskFactorGroup>
)