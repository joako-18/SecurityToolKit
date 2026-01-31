package com.esaudiaz.security

import android.app.Application
import com.esaudiaz.security.core.di.AppContainer

class SecurityToolkitApplication : Application() {

    lateinit var appContainer: AppContainer

    override fun onCreate() {
        super.onCreate()
        appContainer = AppContainer(this)
    }
}
