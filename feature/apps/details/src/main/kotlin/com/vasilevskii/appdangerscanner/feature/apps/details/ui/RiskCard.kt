package com.vasilevskii.appdangerscanner.feature.apps.details.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import com.vasilevskii.appdangerscanner.core.designsystem.theme.AppDimens
import com.vasilevskii.appdangerscanner.core.domain.RiskFactor
import com.vasilevskii.appdangerscanner.core.domain.RiskLevel
import com.vasilevskii.appdangerscanner.core.domain.RiskResult
import com.vasilevskii.appdangerscanner.core.ui_model.AppInfoDetailsWithIcon
import com.vasilevskii.appdangerscanner.core.ui_model.RiskFactorGroup
import com.vasilevskii.appdangerscanner.feature.apps.details.R
import com.vasilevskii.appdangerscanner.feature.apps.details.extensions.titleRes
import com.vasilevskii.appdangerscanner.feature.apps.details.extensions.toColor
import com.vasilevskii.appdangerscanner.feature.apps.details.ui.mapper.RiskExplanationProvider
import com.vasilevskii.appdangerscanner.feature.apps.details.ui.theme.Dimens
import kotlin.collections.forEach

@Composable
fun RiskCard(
    appInfoDetails: AppInfoDetailsWithIcon,
    modifier: Modifier = Modifier
) {
    InfoCard(
        title = stringResource(R.string.apps_details_risk_header),
        modifier = modifier) {
        RiskSummary(appInfoDetails)
        DangerReport(appInfoDetails)
    }
}

@Composable
private fun RiskSummary(
    appInfoDetails: AppInfoDetailsWithIcon,
) {
    InfoRow(
        stringResource(R.string.apps_details_risk_probability),
        "${(appInfoDetails.riskResult.probability * 100).toInt()} %",
    )
    RiskBar((appInfoDetails.riskResult.probability * 100).toInt(), level = appInfoDetails.riskResult.level)
}

@Composable
private fun RiskBar(
    score: Int,
    level: RiskLevel,
) {
    val color = level.toColor()
    val progress = score.coerceIn(0, 100) / 100f

    LinearProgressIndicator(
        progress = {progress},
        modifier = Modifier
            .fillMaxWidth()
            .height(Dimens.ProgressHeight)
            .clip(RoundedCornerShape(AppDimens.CornerS)),
        color = color
    )
}

@Composable
private fun DangerReport(
    appInfoDetailsWithIcon: AppInfoDetailsWithIcon,
) {
    Column(
        modifier = Modifier,
        verticalArrangement = Arrangement.spacedBy(AppDimens.SpaceXL)
    ) {
        DangerHeader(appInfoDetailsWithIcon.riskResult)
        DangerFlagsListByCategory(appInfoDetailsWithIcon.groups)
    }
}

@Composable
private fun DangerHeader(
    riskResult: RiskResult
) {

    val color = riskResult.level.toColor()

    Column {
        Text(
            text = stringResource(riskResult.level.titleRes()),
            color = color,
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.SemiBold
        )
    }
}

@Composable
private fun DangerFlagsListByCategory(
    groups: List<RiskFactorGroup>,
) {
    Column(
        modifier = Modifier,
        verticalArrangement = Arrangement.spacedBy(AppDimens.SpaceXL)
    ) {
        groups.forEach { group ->
            DangerGroupCard(group)
        }
    }
}

@Composable
fun DangerGroupCard(group: RiskFactorGroup) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(AppDimens.CornerM),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = AppDimens.DefaultElevation)
    ) {
        Column(
            modifier = Modifier.padding(AppDimens.SpaceL),
            verticalArrangement = Arrangement.spacedBy(AppDimens.SpaceL)
        ) {
            Text(
                text = stringResource(group.category.titleRes()),
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            HorizontalDivider(
                color = MaterialTheme.colorScheme.outline,
                thickness = Dimens.Divider
            )

            Column(
                verticalArrangement = Arrangement.spacedBy(AppDimens.SpaceL)
            ) {
                group.factors.forEach { factor ->
                    DangerReportRow(factor)
                }
            }
        }
    }
}

@Composable
fun DangerReportRow(factor: RiskFactor) {
    val riskColor = factor.impact.severity.toColor()
    val provider = remember { RiskExplanationProvider() }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = AppDimens.SpaceXS),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(Dimens.CircleSize)
                .background(riskColor, CircleShape)
        )

        Spacer(Modifier.width(AppDimens.SpaceL))

        provider.resolveText(factor)?.let { text ->
            Text(
                text = text,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier.weight(1f)
            )
        }

        Spacer(Modifier.width(AppDimens.SpaceL))

        Column(
            horizontalAlignment = Alignment.End
        ) {
            Text(
                text = "${(factor.probability * 100).toInt()}%",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                fontWeight = FontWeight.Medium
            )

            Text(
                text = stringResource(factor.impact.severity.titleRes()),
                style = MaterialTheme.typography.bodySmall,
                color = riskColor,
                fontWeight = FontWeight.Bold
            )
        }
    }
}