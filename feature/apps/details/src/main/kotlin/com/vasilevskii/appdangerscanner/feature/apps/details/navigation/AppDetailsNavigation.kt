package com.vasilevskii.appdangerscanner.feature.apps.details.navigation


import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavType
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.vasilevskii.appdangerscanner.feature.apps.details.ui.AppDetailsScreen

fun NavGraphBuilder.appDetailsScreen() {
    composable(
        route = "${AppDetailsDestination.route}/{${AppDetailsDestination.ARG_PACKAGE}}",
        arguments = listOf(
            navArgument(AppDetailsDestination.ARG_PACKAGE) {
                type = NavType.StringType
            }
        )
    ) {
        AppDetailsScreen()
    }
}