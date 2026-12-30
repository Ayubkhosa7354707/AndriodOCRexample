package com.ayub.khosa.andriodocrexample

import android.app.Application
import dagger.hilt.android.HiltAndroidApp


@HiltAndroidApp
class OCR : Application() {
    override fun onCreate() {
        super.onCreate()
    }
}