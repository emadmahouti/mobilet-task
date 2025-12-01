package com.emad.core.presentation.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.ui.graphics.Color

data class AppColorScheme(
    val primary: Color = Color.Unspecified,
    val primaryHover: Color = Color.Unspecified,
    val background: Color = Color.Unspecified,
    val strokePrimary: Color = Color.Unspecified,
    val strokeSecondary: Color = Color.Unspecified,
    val strokeBrandVariant: Color = Color.Unspecified,
    val surface: Color = Color.Unspecified,
    val surfaceLow: Color = Color.Unspecified,
    val textPrimaryOnBrand: Color = Color.Unspecified,
    val textPrimary: Color = Color.Unspecified,
    val textTertiary: Color = Color.Unspecified,
    val textSecondary: Color = Color.Unspecified,
    val textPlaceholder: Color = Color.Unspecified,
    val textError: Color = Color.Unspecified,
    val textSuccess: Color = Color.Unspecified,
    val textWarning: Color = Color.Unspecified,
    val textInfo: Color = Color.Unspecified
)

fun lightCustomColorScheme() = AppColorScheme()

fun darkCustomColorScheme() = AppColorScheme(
    primary = Color(0xFF0096EB),
    primaryHover = Color(0xFF076544),
    background = Color(0xFFF7F7F7),
    surface = Color.White,
    surfaceLow =  Color(0xFFE7E7E7),
    strokePrimary = Color(0xFFE7E7E7),
    strokeSecondary = Color(0xFFBEBEBE),
    strokeBrandVariant = Color(0xFF037049),
    textPrimaryOnBrand = Color(0xFFFFFFFF),
    textPrimary = Color(0xFF2E2E2E),
    textTertiary = Color(0xFF888888),
    textSecondary = Color(0xFF4F4F4F),
    textPlaceholder = Color(0xFF888888),
    textError = Color(0xFFB70000),
    textSuccess = Color(0xFF108910),
    textInfo = Color(0xFF2B78C6),
    textWarning = Color(0xFFF35212),
)


val LocalAppColor = compositionLocalOf { lightCustomColorScheme() }

val MaterialTheme.appColorScheme
    @Composable
    @ReadOnlyComposable
    get() = LocalAppColor.current