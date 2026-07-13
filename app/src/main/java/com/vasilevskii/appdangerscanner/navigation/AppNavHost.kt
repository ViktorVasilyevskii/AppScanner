package com.vasilevskii.appdangerscanner.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import com.vasilevskii.appdangerscanner.feature.apps.details.navigation.AppDetailsDestination
import com.vasilevskii.appdangerscanner.feature.apps.details.navigation.appDetailsScreen
import com.vasilevskii.appdangerscanner.feature.apps.list.navigation.AppsListDestination
import com.vasilevskii.appdangerscanner.feature.apps.list.navigation.appsListScreen

@Composable
fun AppNavHost(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = AppsListDestination.route
    ) {
        appsListScreen(
            onAppClick = { packageName ->
                navController.navigate(
                    AppDetailsDestination.createRoute(packageName)
                )
            }
        )

        appDetailsScreen()
    }
}