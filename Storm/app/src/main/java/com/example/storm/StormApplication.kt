package com.example.storm

import android.app.Application
import com.example.storm.data.AppContainer
import com.example.storm.data.DefaultAppContainer

class StormApplication : Application() {
    lateinit var container: AppContainer
    override fun onCreate() {
        super.onCreate()
        container = DefaultAppContainer(this)
    }
}