package com.vasilevskii.appdangerscanner.feature.apps.details.ui.content

import androidx.compose.foundation.lazy.LazyListScope
import com.vasilevskii.appdangerscanner.feature.apps.details.ui.errorcard.ErrorCard

fun LazyListScope.errorContent(
    message: String,
) {
    item {
        ErrorCard(
            message = message
        )
    }
}