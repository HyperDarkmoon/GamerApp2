package tn.esprit.gamerapp.utils

import android.content.Context
import android.content.SharedPreferences
import androidx.core.content.edit


const val PREF_NAME = "user"
const val KEY_EMAIL = "email"
const val KEY_PASSWORD = "password"

/**
 * Returns the app-scoped [SharedPreferences] used to store simple user data.
 */
fun getSharedPref(context: Context): SharedPreferences {
    return context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
}

/**
 * Persists user credentials into [SharedPreferences].
 *
 * Note: For production, prefer encrypted storage and never store raw passwords.
 */
fun saveUserData(context: Context, email: String, password: String) {
    getSharedPref(context).edit {
        putString(KEY_EMAIL, email)
        putString(KEY_PASSWORD, password)
    }
}

/** Clears all stored user data. */
fun clearUserData(context: Context) {
    getSharedPref(context).edit {
        clear()
    }
}

/** Reads the stored email, or an empty string if none. */
fun getEmail(context: Context): String {
    return getSharedPref(context).getString(KEY_EMAIL, "").orEmpty()
}