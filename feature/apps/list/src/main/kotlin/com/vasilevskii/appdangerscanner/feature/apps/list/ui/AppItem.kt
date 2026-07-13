package com.vasilevskii.appdangerscanner.feature.apps.list.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import com.vasilevskii.appdangerscanner.core.designsystem.theme.AppDimens
import com.vasilevskii.appdangerscanner.feature.apps.list.R
import com.vasilevskii.appdangerscanner.feature.apps.list.extensions.toColor
import com.vasilevskii.appdangerscanner.feature.apps.list.ui.theme.Dimens
import com.vasilevskii.appdangerscanner.ui.model.AppInfoDetailsWithIcon

@Composable
fun AppItem(
    app: AppInfoDetailsWithIcon,
    onClick: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val riskColor = app.riskResult?.level?.toColor() ?: MaterialTheme.colorScheme.onBackground

    Card(
        modifier = modifier
            .fillMaxWidth(),
        onClick = { onClick(app.appInfoDetails.packageName) },
        shape = RoundedCornerShape(AppDimens.CornerL),
        elevation = CardDefaults.cardElevation(
            defaultElevation = AppDimens.DefaultElevation
        ),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        )
    ) {
        Row(
            modifier = Modifier.padding(AppDimens.SpaceXL),
            verticalAlignment = Alignment.CenterVertically
        ) {

            AppIcon(
                icon = app.icon,
                contentDescription =  stringResource(
                    R.string.apps_list_app_icon_content_description,
                    app.appInfoDetails.appName
                ),
                modifier = Modifier.size(Dimens.IconSize)
            )

            Spacer(modifier = Modifier.width(AppDimens.SpaceS))

            Column {

                Text(
                    text = app.appInfoDetails.appName,
                    style = MaterialTheme.typography.titleMedium,
                    color = riskColor,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )

                Text(
                    text = app.appInfoDetails.packageName,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}