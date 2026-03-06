package com.example.catalogviewer.data.repositoryImpl

import com.example.catalogviewer.data.dataSource.LocalJsonDataSource
import com.example.catalogviewer.data.mapper.toDomain
import com.example.catalogviewer.domain.repository.CatalogRepository
import com.example.catalogviewer.domain.model.Item
import com.example.catalogviewer.favouritesStore.FavoritesStore
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class CatalogRepositoryImpl @Inject constructor(
    private val dataSource: LocalJsonDataSource,
    private val favoritesStore: FavoritesStore
) : CatalogRepository {

    override suspend fun getItems(): List<Item> {
        return dataSource
            .loadCatalog()
            .items
            .map { it.toDomain() }
    }

    override fun getFavorites(): Flow<Set<String>> {
        return favoritesStore.favoritesFlow
    }

    override suspend fun toggleFavorite(id: String) {
        favoritesStore.toggleFavorite(id)
    }
}