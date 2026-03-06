package com.example.catalogviewer.ui.catalog

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.example.catalogviewer.domain.model.Item

@Composable
fun CatalogScreen(
    viewModel: CatalogViewModel = hiltViewModel() ,
    onItemClick: (Item) -> Unit = {}
) {

    val items by viewModel.filteredItems.collectAsState()
    val favorites by viewModel.favorites.collectAsState(emptySet())

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(top = 50.dp)
    ) {
        SearchBar(
            onSearch = viewModel::onSearchChange
        )
        LazyColumn {
            items(items) { item ->
                ItemRow(
                    item = item,
                    isFavorite = favorites.contains(item.id),
                    onFavoriteClick = {
                        viewModel.toggleFavorite(item.id)
                    },
                    onClick = {
                        onItemClick(item)
                    }
                )
            }
        }
    }
}

@Composable
fun ItemRow(
    item: Item,
    isFavorite: Boolean,
    onFavoriteClick: () -> Unit,
    onClick: () -> Unit
) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(16.dp)
    ) {

        Column(modifier = Modifier.weight(1f)) {
            Text(item.title)
            Text(item.category)
            Text("${item.price}")
            Text("${item.rating}")
        }

        IconButton(onClick = onFavoriteClick) {

            Icon(
                imageVector =
                    if (isFavorite)
                        Icons.Default.Favorite
                    else
                        Icons.Default.FavoriteBorder,
                contentDescription = null
            )
        }
    }
}