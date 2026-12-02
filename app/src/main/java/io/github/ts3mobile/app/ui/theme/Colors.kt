package io.github.ts3mobile.app.ui.theme

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

// Cool surfaces keep channel, chat, and microphone states readable in both themes.
internal fun tailSyncColors(dark: Boolean) = if (dark) DarkColors else LightColors

private val LightColors =
    lightColorScheme(
        primary = Color(0xFF135E83), onPrimary = Color(0xFFFFFFFF),
        primaryContainer = Color(0xFFD6ECF8), onPrimaryContainer = Color(0xFF124867),
        secondary = Color(0xFF435868), onSecondary = Color(0xFFFFFFFF),
        secondaryContainer = Color(0xFFDCE7EE), onSecondaryContainer = Color(0xFF2C4254),
        tertiary = Color(0xFF176B5C), onTertiary = Color(0xFFFFFFFF),
        tertiaryContainer = Color(0xFFD2EEE6), onTertiaryContainer = Color(0xFF115347),
        background = Color(0xFFECF2F6), onBackground = Color(0xFF142431),
        surface = Color(0xFFFCFEFF), onSurface = Color(0xFF142431),
        surfaceVariant = Color(0xFFE4EDF3), onSurfaceVariant = Color(0xFF435868),
        // Material 3 menus/dialogs use these roles instead of surface.
        surfaceDim = Color(0xFFD7E3EB), surfaceBright = Color(0xFFFCFEFF),
        surfaceContainerLowest = Color(0xFFFCFEFF), surfaceContainerLow = Color(0xFFF3F8FB),
        surfaceContainer = Color(0xFFF7FBFD), surfaceContainerHigh = Color(0xFFEBF2F7),
        surfaceContainerHighest = Color(0xFFE1EBF1),
        inverseSurface = Color(0xFF253743), inverseOnSurface = Color(0xFFECF4F8), inversePrimary = Color(0xFFA0D4F2),
        outline = Color(0xFF667D8D), outlineVariant = Color(0xFFCFDDE6),
        surfaceTint = Color.Transparent,
        error = Color(0xFFA33532), onError = Color(0xFFFFFFFF),
        errorContainer = Color(0xFFF9E3E0), onErrorContainer = Color(0xFF862826),
    )

private val DarkColors =
    darkColorScheme(
        primary = Color(0xFF94D1F5), onPrimary = Color(0xFF092C40),
        primaryContainer = Color(0xFF1B4057), onPrimaryContainer = Color(0xFFA0D4F2),
        secondary = Color(0xFFABC1D0), onSecondary = Color(0xFF101D27),
        secondaryContainer = Color(0xFF253744), onSecondaryContainer = Color(0xFFD9E7F0),
        tertiary = Color(0xFF94D6C4), onTertiary = Color(0xFF12382E),
        tertiaryContainer = Color(0xFF20493F), onTertiaryContainer = Color(0xFFB0E9D9),
        background = Color(0xFF101D27), onBackground = Color(0xFFE1EBF2),
        surface = Color(0xFF192B38), onSurface = Color(0xFFE1EBF2),
        surfaceVariant = Color(0xFF253744), onSurfaceVariant = Color(0xFFABC1D0),
        surfaceDim = Color(0xFF101D27), surfaceBright = Color(0xFF354D5D),
        surfaceContainerLowest = Color(0xFF0C1821), surfaceContainerLow = Color(0xFF162530),
        surfaceContainer = Color(0xFF1D303E), surfaceContainerHigh = Color(0xFF243947),
        surfaceContainerHighest = Color(0xFF2B4251),
        inverseSurface = Color(0xFFE1EBF2), inverseOnSurface = Color(0xFF253744), inversePrimary = Color(0xFF124867),
        outline = Color(0xFF8EA6B5), outlineVariant = Color(0xFF415867),
        surfaceTint = Color.Transparent,
        error = Color(0xFFFFABA5), onError = Color(0xFF4A2020),
        errorContainer = Color(0xFF552D2E), onErrorContainer = Color(0xFFFFBEB8),
    )
