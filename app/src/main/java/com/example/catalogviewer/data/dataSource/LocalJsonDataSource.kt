package com.example.catalogviewer.data.dataSource

import android.content.Context
import com.example.catalogviewer.data.model.CatalogDto
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.serialization.json.Json
import javax.inject.Inject

class LocalJsonDataSource @Inject constructor (
    @param:ApplicationContext private val context: Context
) {

    fun loadCatalog(): CatalogDto {
        val json = context.assets.open("catalog.json")
            .bufferedReader()
            .use { it.readText() }

        return Json.decodeFromString(json)
    }
}