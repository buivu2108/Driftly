package com.vtpmobile.driftly.core.di

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import com.vtpmobile.driftly.core.data.repository.AttendanceRepositoryImpl
import com.vtpmobile.driftly.core.data.repository.SubjectRepositoryImpl
import com.vtpmobile.driftly.core.domain.repository.AttendanceRepository
import com.vtpmobile.driftly.core.domain.repository.SubjectRepository
import com.vtpmobile.driftly.settings.data.local.repository.BackupAndRestoreRepositoryImpl
import com.vtpmobile.driftly.settings.domain.repository.BackupAndRestoreRepository
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
    @Binds
    @Singleton
    abstract fun bindSubjectRepository(
        subjectRepositoryImpl: SubjectRepositoryImpl
    ): SubjectRepository

    @Binds
    @Singleton
    abstract fun bindAttendanceRepository(
        attendanceRepositoryImpl: AttendanceRepositoryImpl
    ): AttendanceRepository

    @Binds
    @Singleton
    abstract fun bindBackupAndRestoreRepository(
        backupAndRestoreRepositoryImpl: BackupAndRestoreRepositoryImpl
    ): BackupAndRestoreRepository
}
