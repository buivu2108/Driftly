package com.vtpmobile.driftly.core.di

import android.content.Context
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import com.vtpmobile.driftly.calender.domain.usecase.GetWeekDayLabelsUseCase
import com.vtpmobile.driftly.core.domain.repository.DownloadRepository
import com.vtpmobile.driftly.core.domain.usecase.DownloadApkUseCase
import com.vtpmobile.driftly.settings.domain.usecase.GetAllChangelogsUseCase

@Module
@InstallIn(SingletonComponent::class)
object UseCaseModule {
    @Provides
    fun provideGetWeekDayLabelsUseCase(): GetWeekDayLabelsUseCase =
        GetWeekDayLabelsUseCase()

    @Provides
    fun provideGetChangelogsUseCase(@ApplicationContext context: Context): GetAllChangelogsUseCase =
        GetAllChangelogsUseCase(context)

    @Provides
    fun provideDownloadApkUseCase(repo: DownloadRepository): DownloadApkUseCase =
        DownloadApkUseCase(repo)
}