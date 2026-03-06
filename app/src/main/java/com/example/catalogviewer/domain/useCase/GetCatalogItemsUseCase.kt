package com.example.catalogviewer.domain.useCase

import com.example.catalogviewer.domain.repository.CatalogRepository
import com.example.catalogviewer.domain.model.Item
import jakarta.inject.Inject

class GetCatalogItemsUseCase @Inject constructor(
    private val repository: CatalogRepository
) {

    suspend operator fun invoke(): List<Item> {
        return repository.getItems()
    }

}