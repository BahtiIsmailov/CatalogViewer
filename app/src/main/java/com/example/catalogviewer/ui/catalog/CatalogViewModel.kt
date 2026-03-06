package com.example.catalogviewer.ui.catalog

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.catalogviewer.domain.model.Item
import com.example.catalogviewer.domain.repository.CatalogRepository
import com.example.catalogviewer.domain.useCase.GetCatalogItemsUseCase
import com.example.catalogviewer.domain.useCase.ToggleFavoriteUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

@HiltViewModel
class CatalogViewModel @Inject constructor(
    private val getCatalogItems: GetCatalogItemsUseCase,
    private val toggleFavoriteUseCase: ToggleFavoriteUseCase,
    repository: CatalogRepository
) : ViewModel() {

    private val searchQuery = MutableStateFlow("")

    private val items = MutableStateFlow<List<Item>>(emptyList())

    val favorites = repository.getFavorites()

    val filteredItems =
        combine(items, searchQuery) { list, query ->

            if (query.isBlank()) list
            else list.filter {
                it.title.contains(query, true)
            }

        }.stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(),
            emptyList()
        )

    init {
        viewModelScope.launch {
            items.value = getCatalogItems()
        }
    }

    fun getItemById(id: String?): Item? {
        return items.value.firstOrNull { it.id == id }
    }

    fun onSearchChange(query: String) {
        searchQuery.value = query
    }

    fun toggleFavorite(id: String) {
        viewModelScope.launch {
            toggleFavoriteUseCase(id)
        }
    }
}