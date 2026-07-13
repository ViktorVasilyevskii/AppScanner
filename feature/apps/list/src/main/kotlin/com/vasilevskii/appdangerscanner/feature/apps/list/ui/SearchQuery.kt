package com.vasilevskii.appdangerscanner.feature.apps.list.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import com.vasilevskii.appdangerscanner.core.designsystem.theme.AppDimens
import com.vasilevskii.appdangerscanner.feature.apps.list.R
import com.vasilevskii.appdangerscanner.feature.apps.list.viewmodel.AppsViewModel

@Composable
fun SearchQuery(
    state: AppsListState,
    viewModel: AppsViewModel
) {
    OutlinedTextField(
        value = state.searchQuery,
        onValueChange = viewModel::updateSearchQuery,
        label = { Text(text = stringResource(R.string.apps_list_search_hint), color = MaterialTheme.colorScheme.onSurfaceVariant) },
        textStyle = MaterialTheme.typography.bodyMedium.copy(
            color = MaterialTheme.colorScheme.onBackground,
            fontWeight = FontWeight.Medium
        ),
        singleLine = true,
        trailingIcon = {
            if (state.searchQuery.isNotEmpty()) {
                IconButton(onClick = { viewModel.updateSearchQuery("") }) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_close),
                        contentDescription = stringResource(R.string.apps_list_clear_search_content_description),
                        tint = MaterialTheme.colorScheme.onBackground
                    )
                }
            }
        },
        modifier = Modifier
            .fillMaxWidth()
            .padding(AppDimens.SpaceL)
            .background(MaterialTheme.colorScheme.surface, RoundedCornerShape(AppDimens.CornerS))
    )
}