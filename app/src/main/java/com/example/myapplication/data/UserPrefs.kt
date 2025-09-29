package com.example.myapplication.data

import kotlin.text.get


import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore   // 👈 ESTE IMPORT
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import java.io.IOException

private const val DS_NAME = "user_prefs"
val Context.userDataStore by preferencesDataStore(DS_NAME)

data class User(val name: String, val email: String)

object UserPrefs {
    private val KEY_NAME = stringPreferencesKey("name")
    private val KEY_EMAIL = stringPreferencesKey("email")
    private val KEY_LOGGED = booleanPreferencesKey("logged_in")

    fun currentUser(context: Context): Flow<User?> =
        context.userDataStore.data
            .catch { e -> if (e is IOException) emit(emptyPreferences()) else throw e }
            .map { prefs ->
                val logged = prefs[KEY_LOGGED] ?: false
                val name = prefs[KEY_NAME]
                val email = prefs[KEY_EMAIL]
                if (logged && !name.isNullOrBlank() && !email.isNullOrBlank()) {
                    User(name, email)
                } else null
            }

    suspend fun saveUser(context: Context, name: String, email: String) {
        context.userDataStore.edit { prefs ->
            prefs[KEY_NAME] = name
            prefs[KEY_EMAIL] = email
            prefs[KEY_LOGGED] = true
        }
    }

    suspend fun signOut(context: Context) {
        context.userDataStore.edit { prefs ->
            prefs.remove(KEY_NAME)
            prefs.remove(KEY_EMAIL)
            prefs[KEY_LOGGED] = false
        }
    }
}
