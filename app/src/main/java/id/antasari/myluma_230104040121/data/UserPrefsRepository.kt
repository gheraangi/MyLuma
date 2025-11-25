package id.antasari.myluma_230104040121.data

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import androidx.datastore.preferences.core.edit
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.Flow

private val Context.dataStore by preferencesDataStore("user_prefs")

class UserPrefsRepository(private val context: Context) {
    companion object {
        val NAME_KEY = stringPreferencesKey("user_name")
        val ONBOARD_KEY = booleanPreferencesKey("onboarding_completed")
    }

    val userNameFlow: Flow<String?> = context.dataStore.data.map { pref -> pref[NAME_KEY] }
    val onboardingCompletedFlow: Flow<Boolean> = context.dataStore.data.map { pref -> pref[ONBOARD_KEY] ?: false }

    suspend fun saveUserName(name: String) {
        context.dataStore.edit { pref -> pref[NAME_KEY] = name }
    }

    suspend fun setOnboardingCompleted(value: Boolean) {
        context.dataStore.edit { pref -> pref[ONBOARD_KEY] = value }
    }
}
