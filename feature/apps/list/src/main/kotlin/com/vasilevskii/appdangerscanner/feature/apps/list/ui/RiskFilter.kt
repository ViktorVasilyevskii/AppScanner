package com.vasilevskii.appdangerscanner.feature.apps.list.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.vasilevskii.appdangerscanner.core.designsystem.theme.AppDimens
import com.vasilevskii.appdangerscanner.core.designsystem.theme.AppLevelColors
import com.vasilevskii.appdangerscanner.core.domain.RiskLevel
import com.vasilevskii.appdangerscanner.feature.apps.list.R
import com.vasilevskii.appdangerscanner.feature.apps.list.ui.theme.Dimens

@Composable
fun RiskFilter(
    selected: RiskLevel?,
    onSelect: (RiskLevel?) -> Unit,
    modifier: Modifier = Modifier
) {
    val items = listOf(
        null to riskLevelColor(RiskLevel.NONE),
        RiskLevel.CRITICAL to riskLevelColor(RiskLevel.CRITICAL),
        RiskLevel.HIGH to riskLevelColor(RiskLevel.HIGH),
        RiskLevel.MEDIUM to riskLevelColor(RiskLevel.MEDIUM),
        RiskLevel.LOW to riskLevelColor(RiskLevel.LOW),
        RiskLevel.SAFE to riskLevelColor(RiskLevel.SAFE)
    )

    BoxWithConstraints(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = AppDimens.SpaceM, vertical = AppDimens.SpaceS),
    ) {

        val itemSize = 48.dp
        val spacing = AppDimens.SpaceS

        val maxItemsInRow = ((maxWidth + spacing) / (itemSize + spacing)).toInt()

        val rows = if (items.size > maxItemsInRow) {
            items.chunked((items.size + 1) / 2)
        } else {
            listOf(items)
        }

        Column(
            verticalArrangement = Arrangement.spacedBy(spacing),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            rows.forEach { rowItems ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(
                        spacing,
                        Alignment.CenterHorizontally
                    )
                ) {
                    rowItems.forEach { (level, color) ->
                        RiskItem(level, color, selected, onSelect)
                    }
                }
            }
        }
    }
}

@Composable
fun riskLevelColor(level: RiskLevel): Color {
    return when (level) {
        RiskLevel.NONE -> AppLevelColors.None
        RiskLevel.SAFE -> AppLevelColors.Safe
        RiskLevel.LOW -> AppLevelColors.Low
        RiskLevel.MEDIUM -> AppLevelColors.Medium
        RiskLevel.HIGH -> AppLevelColors.High
        RiskLevel.CRITICAL -> AppLevelColors.Critical
    }
}

@Composable
fun RiskItem(
    level: RiskLevel?,
    color: Color,
    selected: RiskLevel?,
    onSelect: (RiskLevel?) -> Unit,
    modifier: Modifier = Modifier
) {
    val isSelected = selected == level
    val shape = RoundedCornerShape(AppDimens.CornerM)

    val scale by animateFloatAsState(
        targetValue = if (isSelected) 1.1f else 1f,
        label = "scale_anim"
    )

    val borderWidth by animateDpAsState(
        targetValue = if (isSelected) 3.dp else 0.dp,
        label = "border_anim"
    )

    Box(
        modifier = modifier
            .size(48.dp)
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
            }
            .clip(shape)
            .background(color)
            .then(
                if (isSelected) {
                    Modifier.border(borderWidth, Color.White, shape)
                } else Modifier
            )
            .clickable(
                interactionSource = remember { MutableInteractionSource() }
            ) {
                if (isSelected) onSelect(null) else onSelect(level)
            },
        contentAlignment = Alignment.Center
    ) {
        AnimatedVisibility(visible = isSelected) {
            Icon(
                painter = painterResource(id = R.drawable.check_filter_risk_level),
                contentDescription = "Selected risk level",
                tint = Color.White,
                modifier = Modifier.size(Dimens.IconSizeSmall)
            )
        }
    }
}