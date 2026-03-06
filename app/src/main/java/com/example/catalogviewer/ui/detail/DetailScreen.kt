package com.example.catalogviewer.ui.detail

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.example.catalogviewer.ui.catalog.CatalogViewModel

@Composable
fun DetailScreen(
    itemId: String?,
    viewModel: CatalogViewModel = hiltViewModel()
) {

    val item = viewModel.getItemById(itemId)

    item?.let {

        Column(
            modifier = Modifier.padding(top = 50.dp, start = 16.dp, end = 16.dp)
        ) {

            Text(it.title, style = MaterialTheme.typography.headlineMedium)
            Spacer(Modifier.height(16.dp))
            Text("Category: ${it.category}")
            Text("Price: $${it.price}")
            Text("Rating: ${it.rating}")
            Text("ID: ${it.id}")
        }
    }
}