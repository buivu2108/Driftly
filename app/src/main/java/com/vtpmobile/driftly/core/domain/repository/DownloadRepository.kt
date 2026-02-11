package com.vtpmobile.driftly.core.domain.repository

import com.vtpmobile.driftly.core.domain.model.DownloadState

interface DownloadRepository {
    suspend fun downloadApk(
        url: String,
        fileName: String,
        onProgress: (DownloadState) -> Unit
    )

    fun cancelDownload()
}
