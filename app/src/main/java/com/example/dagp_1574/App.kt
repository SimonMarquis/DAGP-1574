package com.example.dagp_1574

import android.app.Application
import com.example.feature.Feature
import dagger.hilt.android.HiltAndroidApp
import javax.inject.Inject

@HiltAndroidApp
class App : Application() {
    @Inject
    lateinit var feature: Feature

    override fun onCreate() {
        super.onCreate()
        feature.toString()
    }
}
