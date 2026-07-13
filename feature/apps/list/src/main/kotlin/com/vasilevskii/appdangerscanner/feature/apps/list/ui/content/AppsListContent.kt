package com.vasilevskii.appdangerscanner.feature.apps.list.ui.content

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import com.vasilevskii.appdangerscanner.core.designsystem.theme.AppDimens
import com.vasilevskii.appdangerscanner.feature.apps.list.ui.AppItem
import com.vasilevskii.appdangerscanner.ui.model.AppInfoDetailsWithIcon

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppsListContent(
    apps: List<AppInfoDetailsWithIcon>,
    onAppClick: (packageName: String) -> Unit
) {

    Box(
        modifier = Modifier.fillMaxSize()
            .padding(AppDimens.SpaceS)
            .clip(RoundedCornerShape(AppDimens.CornerXXL))
    ) {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(
                vertical = AppDimens.SpaceS,
                horizontal = AppDimens.SpaceL
            ),
            verticalArrangement = Arrangement.spacedBy(AppDimens.SpaceXL)
        ) {
            items(
                items = apps ,
                key = { it.appInfoDetails.packageName }
            ) { app ->
                AppItem(
                    app,
                    onAppClick
                )
            }
        }
    }
}