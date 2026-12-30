package com.karuhundeveloper.template

import android.app.Application
import com.karuhundeveloper.template.core.AppState
import com.karuhundeveloper.template.core.Prefs

class TemplateApp : Application() {
    lateinit var prefs: Prefs
        private set

    override fun onCreate() {
        super.onCreate()
        prefs = Prefs(this)
        AppState.restore(
            mode = prefs.mode,
            active = prefs.secondaryActive,
        )
    }
}
