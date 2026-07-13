package com.vasilevskii.appdangerscanner.feature.apps.details.extensions

import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

private fun createFormatter() =
    SimpleDateFormat("dd MMM yyyy", Locale.getDefault())

fun Long.toFormattedDate(): String {
    return createFormatter().format(Date(this))
}