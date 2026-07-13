package com.vasilevskii.appdangerscanner.feature.apps.details.navigation

object AppDetailsDestination {
    const val route = "app_details"
    const val ARG_PACKAGE = "package"

    fun createRoute(packageName: String) =
        "$route/$packageName"
}