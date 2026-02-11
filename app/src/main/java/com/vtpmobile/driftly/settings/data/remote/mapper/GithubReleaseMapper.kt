package com.vtpmobile.driftly.settings.data.remote.mapper

import com.vtpmobile.driftly.settings.data.remote.dto.GitHubReleaseDto
import com.vtpmobile.driftly.settings.domain.model.GitHubRelease

fun GitHubReleaseDto.toDomain(): GitHubRelease {
    val apkAsset = assets.firstOrNull { it.name.endsWith(".apk") }
    return GitHubRelease(
        tagName = tagName,
        apkUrl = apkAsset?.browserDownloadUrl
    )
}
