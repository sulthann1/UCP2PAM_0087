package com.example.ternakku

import android.app.Application
import com.example.ternakku.data.AppContainer
import com.example.ternakku.data.DefaultAppContainer

class TernakKuApplication : Application() {
    lateinit var container: AppContainer
    override fun onCreate() {
        super.onCreate()
        container = DefaultAppContainer(this)
    }
}