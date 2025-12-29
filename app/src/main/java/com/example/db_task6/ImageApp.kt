package com.example.db_task6

import android.app.Application
import android.content.Context

class ImageApp : Application() {
    companion object {
        lateinit var appContext: Context
            private set
    }

    override fun onCreate() {
        super.onCreate()
        appContext = this
    }
}
