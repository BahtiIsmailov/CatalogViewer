package com.example.catalogviewer.domain.repository

import com.example.catalogviewer.domain.model.Item
import kotlinx.coroutines.flow.Flow

interface CatalogRepository {
    suspend fun getItems(): List<Item>
    fun getFavorites(): Flow<Set<String>>
    suspend fun toggleFavorite(id: String)
}