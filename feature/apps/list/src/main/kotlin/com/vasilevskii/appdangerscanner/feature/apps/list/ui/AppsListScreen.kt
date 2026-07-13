package com.vasilevskii.appdangerscanner.feature.apps.list.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource

import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.vasilevskii.appdangerscanner.feature.apps.list.R
import com.vasilevskii.appdangerscanner.feature.apps.list.ui.content.AppsListContent
import com.vasilevskii.appdangerscanner.feature.apps.list.viewmodel.AppsViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppsListScreen(
    viewModel: AppsViewModel = hiltViewModel<AppsViewModel>(),
    onAppClick: (packageName: String) -> Unit
) {
    val state = viewModel.state.collectAsState().value

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.apps_list_title)) },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background,
                    titleContentColor = MaterialTheme.colorScheme.onBackground
                )
            )
        },
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(MaterialTheme.colorScheme.background)
        ) {
            SearchQuery(
                state = state,
                viewModel = viewModel
            )
            when {

                state.isLoading -> {
                    TerminalLoadingScreen()
                }

                state.error != null -> {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = state.error,
                            color = Color.Red
                        )
                    }
                }

                else -> {
                    Column(modifier = Modifier
                        .fillMaxSize()) {

                        RiskFilter(
                            selected = viewModel.selectedRiskLevel.collectAsState().value,
                            onSelect = { viewModel.setRiskFilter(it) }
                        )

                        AppsListContent(
                            apps = viewModel.filteredApps.collectAsState().value,
                            onAppClick = onAppClick
                        )
                    }
                }
            }
        }
    }
}