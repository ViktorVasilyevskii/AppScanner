package com.vasilevskii.appdangerscanner.feature.apps.details.ui.loadingcard

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.vasilevskii.appdangerscanner.core.designsystem.theme.AppDimens

@Composable
fun HeaderLoadingCard(alpha: Float) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Box(
            modifier = Modifier
                .size(64.dp)
                .clip(RoundedCornerShape(AppDimens.CornerM))
                .background(MaterialTheme.colorScheme.surfaceContainerLow .copy(alpha))
        )
        Spacer(modifier = Modifier.width(AppDimens.SpaceL))
        Column {
            Box(
                modifier = Modifier
                    .height(16.dp)
                    .width(140.dp)
                    .clip(RoundedCornerShape(AppDimens.CornerS))
                    .background(MaterialTheme.colorScheme.surfaceContainerLow .copy(alpha))
            )
            Spacer(modifier = Modifier.height(AppDimens.SpaceS))
            Box(
                modifier = Modifier
                    .height(12.dp)
                    .width(100.dp)
                    .clip(RoundedCornerShape(AppDimens.CornerS))
                    .background(MaterialTheme.colorScheme.surfaceContainerLow .copy(alpha))
            )
        }
    }
}

@Composable
fun LoadingCard(lines: Int, alpha: Float) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(AppDimens.CornerM))
            .background(MaterialTheme.colorScheme.surfaceContainerLow .copy(0.2f))
            .padding(16.dp)
    ) {
        repeat(lines) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(14.dp)
                    .clip(RoundedCornerShape(AppDimens.CornerS))
                    .background(MaterialTheme.colorScheme.surfaceContainerLow .copy(alpha))
            )
            if (it != lines - 1) Spacer(modifier = Modifier.height(AppDimens.SpaceM))
        }
    }
}