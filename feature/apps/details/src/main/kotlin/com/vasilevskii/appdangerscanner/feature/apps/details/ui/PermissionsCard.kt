package com.vasilevskii.appdangerscanner.feature.apps.details.ui

import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.vasilevskii.appdangerscanner.core.designsystem.theme.AppDimens
import com.vasilevskii.appdangerscanner.feature.apps.details.R

@Composable
fun PermissionsCard(
    permissions: List<String>?,
    modifier: Modifier = Modifier,
    collapsedCount: Int = 3
) {
    var expanded by rememberSaveable { mutableStateOf(false) }
    val visiblePermissions = if (expanded) permissions else permissions?.take(collapsedCount)

    InfoCard(
        title = "${stringResource(R.string.apps_details_permissions_size)} (${permissions?.size})",
        modifier = modifier
            .fillMaxWidth()
    ) {

        Column(Modifier.animateContentSize()) {
            visiblePermissions?.forEach { PermissionRow(it) }

            permissions?.size?.let {
                if (it > collapsedCount) {
                    Spacer(Modifier.height(AppDimens.SpaceS))
                    ExpandToggle(
                        expanded = expanded,
                        hiddenCount = permissions.size - collapsedCount,
                        onClick = { expanded = !expanded }
                    )
                }
            }
        }
    }
}

@Composable
private fun PermissionRow(permission: String) {
    Text(
        text = permission.substringAfterLast('.'),
        style = MaterialTheme.typography.bodyMedium,
        color = MaterialTheme.colorScheme.onSurfaceVariant
    )
    Spacer(Modifier.height(AppDimens.SpaceS))
}

@Composable
private fun ExpandToggle(
    expanded: Boolean,
    hiddenCount: Int,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(vertical = AppDimens.SpaceS),
        horizontalArrangement = Arrangement.Center
    ) {
        Text(
            text = if (expanded)
                stringResource(R.string.apps_details_show_less)
            else
                "+ $hiddenCount ${stringResource(R.string.apps_details_show_more)}",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.primary
        )
    }
}