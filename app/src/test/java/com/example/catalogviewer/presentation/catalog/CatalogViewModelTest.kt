package com.example.catalogviewer.presentation.catalog

import com.example.catalogviewer.domain.model.Item
import com.example.catalogviewer.domain.repository.CatalogRepository
import com.example.catalogviewer.domain.useCase.GetCatalogItemsUseCase
import com.example.catalogviewer.domain.useCase.ToggleFavoriteUseCase
import com.example.catalogviewer.ui.catalog.CatalogViewModel
import com.example.catalogviewer.util.MainDispatcherRule
import io.mockk.coEvery
import io.mockk.every
import io.mockk.mockk
import junit.framework.TestCase.assertEquals
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Rule
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class CatalogViewModelTest {

    @get:Rule
    val dispatcherRule = MainDispatcherRule()

    private val repository: CatalogRepository = mockk()
    private val getItemsUseCase: GetCatalogItemsUseCase = mockk()
    private val toggleFavoriteUseCase: ToggleFavoriteUseCase = mockk()

    private lateinit var viewModel: CatalogViewModel

    @Before
    fun setup() {

        val items = listOf(
            Item("1", "Kotlin Book", "Tech", 20.0, 4.5),
            Item("2", "Swift Guide", "Tech", 25.0, 4.2)
        )

        coEvery { getItemsUseCase.invoke() } returns items
        every { repository.getFavorites() } returns flowOf(emptySet())

        viewModel = CatalogViewModel(
            getItemsUseCase,
            toggleFavoriteUseCase,
            repository
        )
    }

    @Test
    fun `search filters items correctly`() = runTest {

        viewModel.onSearchChange("kotlin")

        val result = viewModel.filteredItems.first()

        assertEquals(1, result.size)
        assertEquals("Kotlin Book", result.first().title)
    }
}