package com.vasilevskii.appdangerscanner.feature.apps.details.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import com.google.accompanist.drawablepainter.rememberDrawablePainter
import com.vasilevskii.appdangerscanner.core.designsystem.theme.AppDimens
import com.vasilevskii.appdangerscanner.core.ui_model.AppInfoDetailsWithIcon
import com.vasilevskii.appdangerscanner.feature.apps.details.ui.theme.Dimens

@Composable
fun Header(data: AppInfoDetailsWithIcon) {
    Row(verticalAlignment = Alignment.CenterVertically) {

        data.icon?.let {
            Image(
                painter = rememberDrawablePainter(it),
                contentDescription = null,
                modifier = Modifier
                    .size(Dimens.IconSizeLarge)
                    .clip(RoundedCornerShape(AppDimens.CornerM)),
                contentScale = ContentScale.Crop
            )

            Spacer(Modifier.width(AppDimens.SpaceXL))
        }

        Column {
            Text(
                text = data.appInfoDetails.appName,
                style = MaterialTheme.typography.headlineSmall
            )
            Text(
                text = data.appInfoDetails.packageName,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}