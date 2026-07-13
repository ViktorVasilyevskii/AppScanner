package com.vasilevskii.appdangerscanner.feature.apps.list.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.vasilevskii.appdangerscanner.feature.apps.list.R
import kotlinx.coroutines.delay

@Composable
fun TerminalLoadingScreen(
    modifier: Modifier = Modifier,
) {
    val logs = remember { mutableStateListOf<String>() }
    val listState = rememberLazyListState()

    val fakeLogs = listOf(
        stringResource(R.string.loading_booting_scanner_core),
        stringResource(R.string.loading_injecting_security_modules),
        stringResource(R.string.loading_validating_system_integrity),
        stringResource(R.string.loading_scanning_for_anomalies),
        stringResource(R.string.loading_breaking_down_app_signatures),
        stringResource(R.string.loading_deep_environment_analysis)
    )

    val analyzingApplications = stringResource(R.string.loading_analyzing_applications)

    LaunchedEffect(Unit) {
        fakeLogs.forEach {
            logs.add(it)
            delay((500 ..700).random().toLong())
        }

        var dotsCount = 1
        logs.add(analyzingApplications)
        while (true) {
            logs[logs.lastIndex] = analyzingApplications + ".".repeat(dotsCount)

            dotsCount++
            if (dotsCount > 3) {
                dotsCount = 1
            }

            delay(400)
        }
    }

    LaunchedEffect(logs.size) {
        if (logs.isNotEmpty()) {
            listState.scrollToItem(logs.lastIndex)
        }
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        LazyColumn(
            state = listState,
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            items(logs) { line ->
                Text(
                    text = line,
                    color = Color(0xFF00FF00),
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }
    }
}