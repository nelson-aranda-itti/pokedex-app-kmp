package com.nelsonitti.mapapp

import android.app.Application
import com.nelsonitti.mapapp.di.initKoin
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger

class MapApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        initKoin {
            androidLogger()
            androidContext(this@MapApplication)
        }
    }
}
