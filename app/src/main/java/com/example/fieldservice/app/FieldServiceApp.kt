// NOT BUILT LOCALLY (see settings.gradle.kts)
package com.example.fieldservice.app

import android.app.Application

/** Holds the app-wide singletons; a DI framework would replace this in a larger app. */
class FieldServiceApp : Application() {
    lateinit var container: AppContainer
        private set

    override fun onCreate() {
        super.onCreate()
        container = AppContainer(this)
    }
}
