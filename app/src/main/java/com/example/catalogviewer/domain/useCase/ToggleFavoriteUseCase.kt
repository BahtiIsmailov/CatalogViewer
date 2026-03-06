package com.example.catalogviewer.domain.useCase

import com.example.catalogviewer.domain.repository.CatalogRepository
import jakarta.inject.Inject

class ToggleFavoriteUseCase @Inject constructor(
    private val repository: CatalogRepository
) {
    suspend operator fun invoke(id: String) {
        repository.toggleFavorite(id)
    }
}