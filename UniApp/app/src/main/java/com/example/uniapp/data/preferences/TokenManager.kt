package com.example.uniapp.data.preferences

import android.content.Context

object TokenManager {
    private const val PREF_NAME = "auth_prefs"
    private const val TOKEN_KEY = "token"
    private const val USER_ID_KEY = "user_id"
    private const val USER_TYPE_KEY = "user_type"
    private const val EMAIL_KEY = "email"

    fun saveToken(context: Context, token: String, userId: Long, userType: String, email: String) {
        val prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        prefs.edit().apply {
            putString(TOKEN_KEY, token)
            putLong(USER_ID_KEY, userId)
            putString(USER_TYPE_KEY, userType)
            putString(EMAIL_KEY, email)
            apply()
        }
    }

    fun getToken(context: Context): String? {
        val prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        return prefs.getString(TOKEN_KEY, null)
    }

    fun getUserId(context: Context): Long {
        val prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        return prefs.getLong(USER_ID_KEY, -1)
    }

    fun getUserType(context: Context): String? {
        val prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        return prefs.getString(USER_TYPE_KEY, null)
    }

    fun getEmail(context: Context): String? {
        val prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        return prefs.getString(EMAIL_KEY, null)
    }

    fun isLoggedIn(context: Context): Boolean {
        return getToken(context) != null
    }

    fun logout(context: Context) {
        val prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        prefs.edit().clear().apply()
    }
}
