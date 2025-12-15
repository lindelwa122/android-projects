package com.example.easytasks

import android.app.Application
import com.example.easytasks.data.AppContainer
import com.example.easytasks.data.AppDataContainer

class EasyTasksApplication : Application() {
    /**
     * AppContainer instance used by the rest of classes to obtain dependencies
     */
    lateinit var container: AppContainer

    override fun onCreate() {
        super.onCreate()
        container = AppDataContainer(this)
    }
}