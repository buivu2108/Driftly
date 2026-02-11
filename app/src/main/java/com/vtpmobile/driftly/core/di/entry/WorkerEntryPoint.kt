package com.vtpmobile.driftly.core.di.entry

import dagger.hilt.EntryPoint
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import com.vtpmobile.driftly.core.domain.repository.AttendanceRepository
import com.vtpmobile.driftly.settings.domain.usecase.CheckUpdateUseCase

@EntryPoint
@InstallIn(SingletonComponent::class)
interface WorkerEntryPoint {
    fun checkUpdateUseCase(): CheckUpdateUseCase
    fun attendanceRepository(): AttendanceRepository
}
