package com.example.catalogviewer.data.mapper

import com.example.catalogviewer.data.model.ItemDto
import com.example.catalogviewer.domain.model.Item

fun ItemDto.toDomain(): Item {
    return Item(
        id = id,
        title = title,
        category = category,
        price = price,
        rating = rating
    )
}