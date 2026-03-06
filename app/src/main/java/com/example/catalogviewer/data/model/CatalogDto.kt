package com.example.catalogviewer.data.model

import kotlinx.serialization.Serializable

@Serializable
data class CatalogDto(
    val updatedAt: String,
    val items: List<ItemDto>
)

@Serializable
data class ItemDto(
    val id: String,
    val title: String,
    val category: String,
    val price: Double,
    val rating: Double
)