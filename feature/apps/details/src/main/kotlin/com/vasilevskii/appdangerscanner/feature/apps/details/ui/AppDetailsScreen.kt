package com.vasilevskii.appdangerscanner.feature.apps.details.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.vasilevskii.appdangerscanner.feature.apps.details.ui.content.AppDetails
import com.vasilevskii.appdangerscanner.feature.apps.details.viewmodel.AppDetailsViewModel

@Composable
fun AppDetailsScreen(
    viewModel: AppDetailsViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsState()

    AppDetails(state = state)
}
