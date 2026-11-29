package com.example.module3.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import com.example.module3.R

private val Golos = FontFamily(Font(R.font.golos_text))

internal val AppTypography = Typography().run {
    Typography(
        headlineLarge = headlineLarge.copy(fontFamily = Golos),
        headlineMedium = headlineMedium.copy(fontFamily = Golos),
        titleLarge = titleLarge.copy(fontFamily = Golos),
        titleMedium = titleMedium.copy(fontFamily = Golos),
        bodyLarge = bodyLarge.copy(fontFamily = Golos),
        bodyMedium = bodyMedium.copy(fontFamily = Golos),
        labelLarge = labelLarge.copy(fontFamily = Golos),
    )
}