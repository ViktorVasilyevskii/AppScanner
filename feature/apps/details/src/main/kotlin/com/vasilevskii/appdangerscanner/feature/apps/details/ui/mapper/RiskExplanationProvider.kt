package com.vasilevskii.appdangerscanner.feature.apps.details.ui.mapper

import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.vasilevskii.appdangerscanner.core.domain.Permission
import com.vasilevskii.appdangerscanner.core.domain.RiskFactor
import com.vasilevskii.appdangerscanner.core.domain.RiskId
import com.vasilevskii.appdangerscanner.feature.apps.details.R

class RiskExplanationProvider {

    @Composable
    fun resolveText(factor: RiskFactor): String? {
        return if (factor.id == RiskId.PERMISSION) {
            val permission = factor.dangerPermission ?: return null
            val explanation = permissionExplantation(permission) ?: return null
            "${permission.name}: ${stringResource(explanation)}"
        } else {
            explanation(factor.id)?.let { stringResource(it) }
        }
    }

    private fun explanation(id: RiskId): Int? {
        return when (id) {
            RiskId.ACCESSIBILITY_SERVICE -> R.string.risk_rule_accesibility
            RiskId.ACCESSIBILITY_PLUS -> R.string.risk_rule_accessibility_plus
            RiskId.ACCESS_SMS_OTP_BYPASS -> R.string.risk_rule_access_sms_otp_bypass
            RiskId.ACCESS_NOTIFICATIONS_ABUSE -> R.string.risk_rule_access_notifications_abuse
            RiskId.SMS_BOOT_TROJAN_PATTERN -> R.string.risk_rule_sms_boot_trojan_pattern
            RiskId.ACCESS_VPN_TRAFFIC -> R.string.risk_rule_access_vpn_traffic
            RiskId.INSTALLER -> R.string.risk_rule_installer
            RiskId.STORAGE_SMS_FILE -> R.string.risk_rule_storage_sms_file
            RiskId.DEBUGGABLE -> R.string.risk_rule_debuggable
            RiskId.OLD_SDK -> R.string.risk_rule_old_sdk
            RiskId.DROPPER_INSTALL -> R.string.risk_rule_dropper_install
            RiskId.NULL_INSTALLER -> R.string.risk_rule_null_installer
            RiskId.ACCESSIBILITY_OVERLAY_PHISHING -> R.string.risk_accessibility_overlay_phishing
            RiskId.ACCESSIBILITY_OTP_INTERCEPTION -> R.string.risk_accessibility_otp_interception
            RiskId.ACCESSIBILITY_APP_INSTALL_ABUSE -> R.string.risk_accessibility_app_install_abuse
            RiskId.ACCESSIBILITY_CALL_LOG_ABUSE -> R.string.risk_accessibility_call_log_abuse
            RiskId.ACCESSIBILITY_MEDIA_SPYING -> R.string.risk_accessibility_media_spying
            RiskId.ACCESSIBILITY_PERSISTENCE -> R.string.risk_accessibility_persistence
            else -> null
        }
    }

    private fun permissionExplantation(dangerPermission: Permission?): Int? {
        return when (dangerPermission) {
            Permission.BIND_ACCESSIBILITY_SERVICE -> R.string.perm_bind_accessibility_service
            Permission.SYSTEM_ALERT_WINDOW -> R.string.perm_system_alert_window
            Permission.MANAGE_EXTERNAL_STORAGE -> R.string.perm_manage_external_storage
            Permission.SEND_SMS -> R.string.perm_send_sms
            Permission.RECEIVE_SMS -> R.string.perm_receive_sms
            Permission.READ_SMS -> R.string.perm_read_sms
            Permission.REQUEST_INSTALL_PACKAGES -> R.string.perm_request_install_packages
            Permission.QUERY_ALL_PACKAGES -> R.string.perm_query_all_packages
            Permission.READ_PHONE_STATE -> R.string.perm_read_phone_state
            Permission.PROCESS_OUTGOING_CALLS -> R.string.perm_process_outgoing_calls
            Permission.READ_CALL_LOG -> R.string.perm_read_call_log
            Permission.CALL_PHONE -> R.string.perm_call_phone
            Permission.ACCESS_FINE_LOCATION -> R.string.perm_access_fine_location
            Permission.ACCESS_BACKGROUND_LOCATION -> R.string.perm_access_background_location
            Permission.RECEIVE_BOOT_COMPLETED -> R.string.perm_receive_boot_completed
            Permission.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS -> R.string.perm_ignore_battery_optimizations
            Permission.CAMERA -> R.string.perm_camera
            Permission.RECORD_AUDIO -> R.string.perm_record_audio
            Permission.NEARBY_WIFI_DEVICES -> R.string.perm_nearby_wifi_devices
            Permission.BLUETOOTH_CONNECT -> R.string.perm_bluetooth_connect
            Permission.POST_NOTIFICATIONS -> R.string.perm_post_notifications
            Permission.READ_MEDIA_IMAGES -> R.string.perm_read_media_images
            else -> null
        }
    }
}
