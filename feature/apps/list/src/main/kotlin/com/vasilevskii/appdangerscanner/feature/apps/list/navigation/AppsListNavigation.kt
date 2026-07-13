package com.vasilevskii.appdangerscanner.feature.apps.list.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.vasilevskii.appdangerscanner.feature.apps.list.ui.AppsListScreen

fun NavGraphBuilder.appsListScreen(
    onAppClick: (String) -> Unit
) {
    composable(AppsListDestination.route) {
        AppsListScreen(onAppClick = onAppClick)
    }
}