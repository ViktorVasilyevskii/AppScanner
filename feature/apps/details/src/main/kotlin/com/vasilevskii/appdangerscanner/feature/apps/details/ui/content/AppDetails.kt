package com.vasilevskii.appdangerscanner.feature.apps.details.ui.content

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import com.vasilevskii.appdangerscanner.core.designsystem.theme.AppDimens
import com.vasilevskii.appdangerscanner.feature.apps.details.ui.AppDetailsState
import com.vasilevskii.appdangerscanner.feature.apps.details.ui.theme.Dimens

@Composable
fun AppDetails(
    modifier: Modifier = Modifier,
    state: AppDetailsState,
) {

    val transition = rememberInfiniteTransition()
    val alpha by transition.animateFloat(
        Dimens.AnimationAlphaMin, Dimens.AnimationAlphaMax,
        animationSpec = infiniteRepeatable(
            animation = tween(Dimens.AnimationDuration, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        )
    )

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .systemBarsPadding()
            .navigationBarsPadding(),
        contentPadding = PaddingValues(AppDimens.SpaceXL),
        verticalArrangement = Arrangement.spacedBy(AppDimens.SpaceL)
    ) {
        when {
            state.isLoading -> {
                loadingContent(alpha = alpha)
            }
            state.error != null -> {
                errorContent(state.error)
            }
            state.data != null -> {
                dataContent(state.data)
            }
        }
    }
}

