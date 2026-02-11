package com.vtpmobile.driftly.core.domain.provider

import com.vtpmobile.driftly.core.presentation.provider.AppSeedColors
import com.vtpmobile.driftly.core.presentation.provider.SeedColor

object SeedColorProvider {
    val seed = AppSeedColors.Color05.colors

    var primary: Int = seed.primary
    var secondary: Int = seed.secondary
    var tertiary: Int = seed.tertiary

    fun setSeedColor(seed: SeedColor) {
        primary = seed.primary
        secondary = seed.secondary
        tertiary = seed.tertiary
    }
}