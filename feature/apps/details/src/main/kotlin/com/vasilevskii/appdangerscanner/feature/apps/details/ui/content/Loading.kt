package com.vasilevskii.appdangerscanner.feature.apps.details.ui.content

import androidx.compose.foundation.lazy.LazyListScope
import com.vasilevskii.appdangerscanner.feature.apps.details.ui.loadingcard.HeaderLoadingCard
import com.vasilevskii.appdangerscanner.feature.apps.details.ui.loadingcard.LoadingCard

fun LazyListScope.loadingContent (
    alpha: Float
) {
    item {
       HeaderLoadingCard(alpha = alpha)
    }
    item {
        LoadingCard(lines = 5, alpha = alpha)
    }
}