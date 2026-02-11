package com.vtpmobile.driftly.settings.domain.model

import com.vtpmobile.driftly.core.data.model.AttendanceEntity
import com.vtpmobile.driftly.core.data.model.SubjectEntity
import kotlinx.serialization.Serializable

@Serializable
data class BackupData(
    val settings: Map<String, String?>? = null,
    val attendance: List<AttendanceEntity>? = null,
    val subjects: List<SubjectEntity>? = null,
    val backupTime: String
)
