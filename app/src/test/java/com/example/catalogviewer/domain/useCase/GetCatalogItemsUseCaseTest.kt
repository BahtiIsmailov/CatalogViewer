package com.example.catalogviewer.domain.useCase

import com.example.catalogviewer.domain.model.Item
import com.example.catalogviewer.domain.repository.CatalogRepository
import com.example.catalogviewer.util.MainDispatcherRule
import io.mockk.coEvery
import io.mockk.mockk
import junit.framework.TestCase.assertEquals
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Rule
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class GetCatalogItemsUseCaseTest {

    @get:Rule
    val dispatcherRule = MainDispatcherRule()

    private val repository: CatalogRepository = mockk()

    private lateinit var useCase: GetCatalogItemsUseCase

    @Before
    fun setup() {
        useCase = GetCatalogItemsUseCase(repository)
    }

    @Test
    fun `should return items from repository`() = runTest {

        val items = listOf(
            Item("1", "Kotlin Book", "Tech", 20.0, 4.5)
        )

        coEvery { repository.getItems() } returns items

        val result = useCase()

        assertEquals(1, result.size)
        assertEquals("Kotlin Book", result.first().title)
    }
}