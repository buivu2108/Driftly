package com.vtpmobile.driftly.avatar.model

data class AvatarBanner(
    val imageResId: Int,
    val price: String,
    val isLock: Boolean = false
)