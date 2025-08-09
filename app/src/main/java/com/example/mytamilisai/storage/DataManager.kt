package com.example.mytamilisai.storage

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class DataManager(private val context: Context) {
    companion object{
        // At the top level of your kotlin file:
        val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "UserAuth")
        val USER_TOKEN = stringPreferencesKey("user_token")
        val USER_NAME = stringPreferencesKey("user_name")
    }
    val userToken: Flow<String> = context.dataStore.data
        .map { preferences ->
            preferences[USER_TOKEN] ?: ""
        }
    val userName: Flow<String> = context.dataStore.data
        .map { preferences ->
            preferences[USER_NAME] ?: ""
        }

    suspend fun saveToken(authToken:String){
        context.dataStore.edit { preferences->
            preferences[USER_TOKEN] = authToken
        }
    }
    suspend fun saveName(userName:String){
        context.dataStore.edit { preferences->
            preferences[USER_NAME] = userName
        }
    }
}