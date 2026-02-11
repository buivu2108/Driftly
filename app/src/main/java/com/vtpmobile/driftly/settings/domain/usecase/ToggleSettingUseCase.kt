package com.vtpmobile.driftly.settings.domain.usecase

import com.vtpmobile.driftly.settings.data.local.SettingsKeys
import com.vtpmobile.driftly.settings.domain.repository.SettingsRepository

class ToggleSettingUseCase(private val repo: SettingsRepository) {
    suspend operator fun invoke(key: SettingsKeys) = repo.toggleSetting(key)
}