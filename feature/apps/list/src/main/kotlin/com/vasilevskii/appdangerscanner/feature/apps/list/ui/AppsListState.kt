package com.vasilevskii.appdangerscanner.feature.apps.list.ui

import com.vasilevskii.appdangerscanner.ui.model.AppInfoDetailsWithIcon

data class AppsListState(
    val apps: List<AppInfoDetailsWithIcon> = emptyList(),
    val searchQuery: String = "",
    val isLoading: Boolean = false,
    val error: String? = null
)