package com.vtpmobile.driftly

import android.annotation.SuppressLint
import android.app.Application
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class App : Application() {
    override fun onCreate() {
        super.onCreate()
        myApplicationInstance = this
    }

    companion object {
        @SuppressLint("StaticFieldLeak")
        private lateinit var myApplicationInstance: App

        fun get(): App {
            return myApplicationInstance
        }
    }
}

