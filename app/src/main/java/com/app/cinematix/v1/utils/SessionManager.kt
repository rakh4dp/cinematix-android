package com.app.cinematix.v1.utils

import android.content.Context
import android.content.SharedPreferences

class SessionManager(context: Context) {
    private val prefs: SharedPreferences = context.getSharedPreferences("CinemaTixPrefs", Context.MODE_PRIVATE)

    var isLoggedIn: Boolean
        get() = prefs.getBoolean("IS_LOGGED_IN", false)
        set(value) = prefs.edit().putBoolean("IS_LOGGED_IN", value).apply()

    var userName: String?
        get() = prefs.getString("USER_NAME", "John Doe")
        set(value) = prefs.edit().putString("USER_NAME", value).apply()
        
    fun logout() {
        prefs.edit().clear().apply()
    }
}
