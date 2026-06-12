package dev.chrismerck.kairos.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontVariation
import androidx.compose.ui.text.font.FontWeight
import dev.chrismerck.kairos.R

val FunnelDisplayFamily = FontFamily(
    Font(
        resId = R.font.funnel_display,
        weight = FontWeight.ExtraBold,
        variationSettings = FontVariation.Settings(
            FontVariation.weight(800)
        )
    )
)

val FunnelSansFamily = FontFamily(
    Font(
        resId = R.font.funnel_sans,
        weight = FontWeight.Normal,
        variationSettings = FontVariation.Settings(
            FontVariation.weight(400)
        )
    )
)

// Apply FunnelSans across every M3 text style so it becomes the app-wide default.
private val base = Typography()
val Typography = Typography(
    displayLarge = base.displayLarge.copy(fontFamily = FunnelSansFamily),
    displayMedium = base.displayMedium.copy(fontFamily = FunnelSansFamily),
    displaySmall = base.displaySmall.copy(fontFamily = FunnelSansFamily),
    headlineLarge = base.headlineLarge.copy(fontFamily = FunnelSansFamily),
    headlineMedium = base.headlineMedium.copy(fontFamily = FunnelSansFamily),
    headlineSmall = base.headlineSmall.copy(fontFamily = FunnelSansFamily),
    titleLarge = base.titleLarge.copy(fontFamily = FunnelSansFamily),
    titleMedium = base.titleMedium.copy(fontFamily = FunnelSansFamily),
    titleSmall = base.titleSmall.copy(fontFamily = FunnelSansFamily),
    bodyLarge = base.bodyLarge.copy(fontFamily = FunnelSansFamily),
    bodyMedium = base.bodyMedium.copy(fontFamily = FunnelSansFamily),
    bodySmall = base.bodySmall.copy(fontFamily = FunnelSansFamily),
    labelLarge = base.labelLarge.copy(fontFamily = FunnelSansFamily),
    labelMedium = base.labelMedium.copy(fontFamily = FunnelSansFamily),
    labelSmall = base.labelSmall.copy(fontFamily = FunnelSansFamily),
)
