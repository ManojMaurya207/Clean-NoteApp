package com.medprimetech.clean_noteapp.core.crashhandler

import android.app.Application
import cat.ereza.customactivityoncrash.config.CaocConfig
import com.medprimetech.clean_noteapp.feature_note.presentation.MainActivity

class MyApp : Application() {
    override fun onCreate() {
        super.onCreate()
        // Configure crash handling
        CaocConfig.Builder.create()
            .errorActivity(MyCrashActivity::class.java) // Custom crash UI
            .restartActivity(MainActivity::class.java)  // Activity to restart
            .showErrorDetails(true)                     // Show stacktrace
            .trackActivities(true)                      // Tracks last activity
            .apply()                                    // Apply globally
    }
}
