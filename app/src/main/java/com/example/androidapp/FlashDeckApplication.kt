package com.example.androidapp

import android.app.Application
import com.example.androidapp.di.appModule
import com.example.androidapp.di.networkModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin

class FlashDeckApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidLogger()
            androidContext(this@FlashDeckApplication)
            modules(networkModule, appModule)
        }
    }
}