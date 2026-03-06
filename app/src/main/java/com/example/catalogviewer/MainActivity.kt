package com.example.catalogviewer

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.catalogviewer.domain.model.Item
import com.example.catalogviewer.navigation.AppNavigation
import com.example.catalogviewer.ui.catalog.CatalogScreen
import com.example.catalogviewer.ui.catalog.ItemRow
import com.example.catalogviewer.ui.theme.CatalogViewerTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CatalogViewerTheme {
                AppNavigation()
            }
        }
    }
}

@Composable
fun CatalogScreenPreviewContent() {
    val items = listOf(
        Item("1", "The Blue Fox", "Fiction", 12.99, 4.4),
        Item("2", "Data Sketches", "Non-Fiction", 32.0, 4.8)
    )
    LazyColumn {
        items(items) {
            ItemRow(it, false,{},{})
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CatalogPreview() {
    CatalogViewerTheme {
        CatalogScreenPreviewContent()
    }
}