package com.vasilevskii.appdangerscanner.feature.apps.details.ui.content

import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import com.vasilevskii.appdangerscanner.core.ui_model.AppInfoDetailsWithIcon
import com.vasilevskii.appdangerscanner.feature.apps.details.R
import com.vasilevskii.appdangerscanner.feature.apps.details.extensions.copyable
import com.vasilevskii.appdangerscanner.feature.apps.details.extensions.toFormattedDate
import com.vasilevskii.appdangerscanner.feature.apps.details.ui.Header
import com.vasilevskii.appdangerscanner.feature.apps.details.ui.InfoCard
import com.vasilevskii.appdangerscanner.feature.apps.details.ui.InfoRow
import com.vasilevskii.appdangerscanner.feature.apps.details.ui.PermissionsCard
import com.vasilevskii.appdangerscanner.feature.apps.details.ui.RiskCard

fun LazyListScope.dataContent (
    data: AppInfoDetailsWithIcon
){
    item {
        Header(data)
    }

    item {
        val context = LocalContext.current

        InfoCard(stringResource(R.string.apps_details_header)) {
            InfoRow(
                stringResource(R.string.apps_details_package_name),
                data.appInfoDetails.packageName,
                modifier = Modifier.copyable(
                    context = context,
                    text = data.appInfoDetails.packageName,
                    label = "package name"
                )
            )

            data.appInfoDetails.versionName?.let {
                InfoRow(stringResource(R.string.apps_details_version), it)
            }

            data.appInfoDetails.versionCode?.let {
                InfoRow(stringResource(R.string.apps_details_version_code), it.toString())
            }

            InfoRow(
                stringResource(R.string.apps_details_type),
                if (data.appInfoDetails.isSystemApp)
                    stringResource(R.string.apps_details_type_system_app)
                else
                    stringResource(R.string.apps_details_type_user_app)
            )

            InfoRow(
                stringResource(R.string.apps_details_target_sdk),
                data.appInfoDetails.targetSdkVersion.toString()
            )

            data.appInfoDetails.installer?.let {
                InfoRow(stringResource(R.string.apps_details_installer), it)
            }
        }
    }

    data.let { appInfoDetails ->
        item {
            RiskCard(appInfoDetails)
        }
    }

    if (data.appInfoDetails.permissions?.isEmpty() == false) {
        item {
            PermissionsCard(data.appInfoDetails.permissions)
        }
    }

    if (data.appInfoDetails.installTime > 0 || data.appInfoDetails.updateTime > 0) {
        item {
            InfoCard(title = stringResource(R.string.apps_details_dates_header)) {
                if (data.appInfoDetails.installTime > 0) {
                    InfoRow(
                        stringResource(R.string.apps_details_installed),
                        data.appInfoDetails.installTime.toFormattedDate()
                    )
                }
                if (data.appInfoDetails.updateTime > 0) {
                    InfoRow(
                        stringResource(R.string.apps_details_updated),
                        data.appInfoDetails.updateTime.toFormattedDate()
                    )
                }
            }
        }
    }
}