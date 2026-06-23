package com.example.fitnessapp.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.*
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "user_settings")

class UserDataStore(private val context: Context) {

    companion object {
        val KEY_HEIGHT = stringPreferencesKey("height")
        val KEY_WEIGHT = stringPreferencesKey("weight")
        val KEY_AGE = stringPreferencesKey("age")
        val KEY_STEP_GOAL = intPreferencesKey("step_goal")
    }

    val heightFlow: Flow<String> = context.dataStore.data.map { it[KEY_HEIGHT] ?: "" }
    val weightFlow: Flow<String> = context.dataStore.data.map { it[KEY_WEIGHT] ?: "" }
    val ageFlow: Flow<String> = context.dataStore.data.map { it[KEY_AGE] ?: "" }
    val stepGoalFlow: Flow<Int> = context.dataStore.data.map { it[KEY_STEP_GOAL] ?: 10000 }

    suspend fun savePhysicalParams(height: String, weight: String, age: String) {
        context.dataStore.edit { preferences ->
            preferences[KEY_HEIGHT] = height
            preferences[KEY_WEIGHT] = weight
            preferences[KEY_AGE] = age
        }
    }

    suspend fun saveStepGoal(goal: Int) {
        context.dataStore.edit { preferences ->
            preferences[KEY_STEP_GOAL] = goal
        }
    }

    suspend fun clearAllData() {
        context.dataStore.edit { preferences ->
            preferences.clear()
        }
    }
}