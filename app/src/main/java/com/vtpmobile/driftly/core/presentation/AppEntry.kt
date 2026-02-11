package com.vtpmobile.driftly.core.presentation

import android.util.Log
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.vtpmobile.driftly.BuildConfig
import com.vtpmobile.driftly.core.common.LocalSettings
import com.vtpmobile.driftly.core.presentation.components.bottomsheet.ChangelogBottomSheet
import com.vtpmobile.driftly.core.presentation.components.bottomsheet.UpdateBottomSheet
import com.vtpmobile.driftly.navigation.Navigation
import com.vtpmobile.driftly.settings.data.local.SettingsKeys
import com.vtpmobile.driftly.settings.domain.model.UpdateResult
import com.vtpmobile.driftly.settings.presentation.page.autoupdate.viewmodel.AutoUpdateViewModel
import com.vtpmobile.driftly.settings.presentation.viewmodel.SettingsViewModel
import kotlinx.coroutines.flow.collectLatest

@Composable
fun AppEntry(
    autoUpdateViewModel: AutoUpdateViewModel = hiltViewModel(),
    settingsViewModel: SettingsViewModel = hiltViewModel()
) {
    var showUpdateSheet by rememberSaveable { mutableStateOf(false) }
    var showChangelogSheet by rememberSaveable { mutableStateOf(false) }
    var tagName by rememberSaveable { mutableStateOf(BuildConfig.VERSION_NAME) }
    var apkUrl by rememberSaveable { mutableStateOf("") }
    val savedVersionCode = LocalSettings.current.savedVersionCode

    LaunchedEffect(Unit) {
        autoUpdateViewModel.updateEvents.collectLatest { result ->
            if (result is UpdateResult.Success && result.isUpdateAvailable) {
                tagName = result.release.tagName
                apkUrl = result.release.apkUrl.toString()
                Log.d("AppEntry", result.release.apkUrl.toString())
                showUpdateSheet = true
            }
        }
    }

    LaunchedEffect(savedVersionCode) {
        showChangelogSheet = savedVersionCode < BuildConfig.VERSION_CODE
    }

    Surface {
        Navigation()

        /*if (showUpdateSheet) {
            UpdateBottomSheet(
                onDismiss = { showUpdateSheet = false },
                latestVersion = tagName,
                apkUrl = apkUrl,
            )
        }

        if (showChangelogSheet) {
            ChangelogBottomSheet(
                onDismiss = {
                    showChangelogSheet = false
                    settingsViewModel.setInt(
                        SettingsKeys.SAVED_VERSION_CODE,
                        BuildConfig.VERSION_CODE
                    )
                }
            )
        }*/
    }
}
