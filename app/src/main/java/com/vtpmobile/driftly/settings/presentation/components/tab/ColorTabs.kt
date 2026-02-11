@file:OptIn(ExperimentalMaterial3ExpressiveApi::class)

package com.vtpmobile.driftly.settings.presentation.components.tab

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.vtpmobile.driftly.core.common.LocalSeedColor
import com.vtpmobile.driftly.core.common.LocalSettings
import com.vtpmobile.driftly.core.common.LocalTonalPalette
import com.vtpmobile.driftly.settings.presentation.components.button.PaletteWheel
import com.vtpmobile.driftly.settings.presentation.page.lookandfeel.viewmodel.LookAndFeelViewModel

@Composable
fun ColorTabs(
    modifier: Modifier = Modifier,
    lookAndFeelViewModel: LookAndFeelViewModel = hiltViewModel()
) {
    val tonalPalettes = LocalTonalPalette.current
    val groupedPalettes = tonalPalettes.chunked(4)
    val pagerState = rememberPagerState(initialPage = 0) { groupedPalettes.size }

    Column(modifier = modifier) {
        HorizontalPager(
            state = pagerState,
            modifier = Modifier.fillMaxWidth()
        ) { page ->
            Row(
                modifier = Modifier
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                groupedPalettes[page].forEach { palette ->
                    val isChecked = LocalSeedColor.current == palette.colors
                    val isDynamicColor = LocalSettings.current.isDynamicColor

                    PaletteWheel(
                        seedColor = palette.colors,
                        onClick = {
                            lookAndFeelViewModel.setSeedColor(seed = palette.colors)
                            lookAndFeelViewModel.disableDynamicColors()
                        },
                        isChecked = isChecked && !isDynamicColor,
                    )
                }
            }
        }

        Spacer(Modifier.height(12.dp))
    }
}

