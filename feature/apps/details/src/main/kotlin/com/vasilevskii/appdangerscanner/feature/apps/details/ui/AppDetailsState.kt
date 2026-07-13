package com.vasilevskii.appdangerscanner.feature.apps.details.ui

import com.vasilevskii.appdangerscanner.core.ui_model.AppInfoDetailsWithIcon

data class AppDetailsState(
    val isLoading: Boolean = false,
    val data: AppInfoDetailsWithIcon? = null,
    val error: String? = null
)