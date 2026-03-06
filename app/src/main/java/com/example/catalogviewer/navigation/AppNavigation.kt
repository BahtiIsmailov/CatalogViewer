package com.example.catalogviewer.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.catalogviewer.ui.catalog.CatalogScreen
import com.example.catalogviewer.ui.detail.DetailScreen

@Composable
fun AppNavigation() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "catalog"
    ) {

        composable("catalog") {

            CatalogScreen(
                onItemClick = { item ->
                    navController.navigate("detail/${item.id}")
                }
            )
        }

        composable(
            route = "detail/{itemId}"
        ) { backStackEntry ->

            val itemId = backStackEntry.arguments?.getString("itemId")

            DetailScreen(itemId)
        }
    }
}