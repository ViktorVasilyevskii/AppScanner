package com.vasilevskii.appdangerscanner.feature.apps.details.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.vasilevskii.appdangerscanner.core.designsystem.theme.AppDimens

@Composable
fun InfoCard(
    title: String,
    modifier: Modifier = Modifier,
    content: @Composable ColumnScope.() -> Unit
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        shape = RoundedCornerShape(size = AppDimens.CornerL),
        elevation = CardDefaults.cardElevation(defaultElevation = AppDimens.DefaultElevation)
    ) {
        Column(
            modifier.padding(AppDimens.SpaceL),
            verticalArrangement = Arrangement.spacedBy(AppDimens.SpaceS)
        ) {
            Text(
                text = title,
                color = MaterialTheme.colorScheme.onBackground
            )
            content()
        }
    }
}