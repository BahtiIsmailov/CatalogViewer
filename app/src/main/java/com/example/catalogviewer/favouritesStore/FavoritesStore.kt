package com.example.catalogviewer.favouritesStore

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import jakarta.inject.Inject
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlin.collections.emptySet
import dagger.hilt.android.qualifiers.ApplicationContext

class FavoritesStore @Inject constructor(
     private val context: Context
) {

    private val Context.dataStore by preferencesDataStore(name = "favorites")

    private val favoritesKey = stringSetPreferencesKey("favorites")

    suspend fun toggleFavorite(id: String) {
        context.dataStore.edit { prefs ->
            val current = prefs[favoritesKey] ?: emptySet()
            prefs[favoritesKey] =
                if (current.contains(id))
                    current - id
                else
                    current + id
        }
    }

    val favoritesFlow: Flow<Set<String>> =
        context.dataStore.data.map { prefs ->
            prefs[favoritesKey] ?: emptySet()
        }
}