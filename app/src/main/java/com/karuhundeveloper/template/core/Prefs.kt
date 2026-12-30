package com.karuhundeveloper.template.core

import android.content.Context
import android.content.SharedPreferences
import com.karuhundeveloper.template.engine.AppMode

/**
 * Simple SharedPreferences wrapper for lightweight app settings.
 * Never persist sensitive user captures or session activity logs here.
 */
class Prefs(context: Context) {
    // TODO(template): Rename preferences file to match your app slug.
    private val prefs: SharedPreferences =
        context.getSharedPreferences("app_template_prefs", Context.MODE_PRIVATE)

    var mode: AppMode
        get() = AppMode.fromKey(prefs.getString(KEY_MODE, AppMode.STANDARD.key))
        set(value) {
            prefs.edit().putString(KEY_MODE, value.key).apply()
        }

    var secondaryActive: Boolean
        get() = prefs.getBoolean(KEY_SECONDARY_ACTIVE, false)
        set(value) {
            prefs.edit().putBoolean(KEY_SECONDARY_ACTIVE, value).apply()
        }

    companion object {
        private const val KEY_MODE = "mode"
        private const val KEY_SECONDARY_ACTIVE = "secondary_active"
    }
}
