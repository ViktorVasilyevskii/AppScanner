package com.vasilevskii.appdangerscanner.core.designsystem.theme

import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.compose.material3.Typography

val AppTypography = Typography(

    headlineSmall = TextStyle(
        fontSize = 20.sp,
        fontWeight = FontWeight.SemiBold
    ),

    bodyMedium = TextStyle(
        fontSize = 14.sp
    ),

    bodySmall = TextStyle(
        fontSize = 12.sp
    ),

    labelSmall = TextStyle(
        fontSize = 11.sp
    )
)