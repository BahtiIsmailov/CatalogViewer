package com.example.catalogviewer.di

import android.content.Context
import com.example.catalogviewer.data.dataSource.LocalJsonDataSource
import com.example.catalogviewer.data.repositoryImpl.CatalogRepositoryImpl
import com.example.catalogviewer.domain.repository.CatalogRepository
import com.example.catalogviewer.favouritesStore.FavoritesStore
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import jakarta.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    fun provideRepository(
        dataSource: LocalJsonDataSource,
        favoritesStore: FavoritesStore
    ): CatalogRepository {
        return CatalogRepositoryImpl(dataSource, favoritesStore)
    }

    @Provides
    @Singleton
    fun provideFavoritesStore(
        @ApplicationContext context: Context
    ): FavoritesStore {
        return FavoritesStore(context)
    }

}