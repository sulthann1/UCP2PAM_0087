package com.example.ternakku.data

import android.content.Context

class TokenManager(context: Context) {
    private val prefs = context.getSharedPreferences("ternakku_prefs", Context.MODE_PRIVATE)

    fun saveSession(token: String, username: String) {
        prefs.edit()
            .putString("jwt_token", token)
            .putString("username", username)
            .apply()
    }

    fun getToken(): String? = prefs.getString("jwt_token", null)

    fun getUsername(): String = prefs.getString("username", "") ?: ""

    fun clearSession() {
        prefs.edit().clear().apply()
    }
}