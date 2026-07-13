package com.vasilevskii.appdangerscanner.feature.apps.details.extensions

import android.content.Context
import androidx.compose.foundation.clickable
import androidx.compose.ui.Modifier
import com.vasilevskii.appdangerscanner.core.android.copyToClipboard

fun Modifier.copyable(
    context: Context,
    text: String,
    label: String
): Modifier = this.then(
    Modifier.clickable {
        context.copyToClipboard(label = label, text = text)
    }
)