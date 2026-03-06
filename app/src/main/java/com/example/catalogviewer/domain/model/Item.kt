package com.example.catalogviewer.domain.model

data class Item(
    val id: String,
    val title: String,
    val category: String,
    val price: Double,
    val rating: Double
)