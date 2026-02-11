package com.vtpmobile.driftly.settings.domain.repository

import com.vtpmobile.driftly.settings.domain.model.UpdateResult

interface UpdateRepository {
    suspend fun fetchLatestRelease(includePrerelease:Boolean): UpdateResult
}