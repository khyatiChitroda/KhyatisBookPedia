package com.khyati.khyatisbookpedia.di

import com.khyati.khyatisbookpedia.repository.BooksRepository
import com.khyati.khyatisbookpedia.repository.BooksRepositoryImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
interface BookModule {

    @Binds
    fun bindBooksRepository(
        implementation: BooksRepositoryImpl
    ): BooksRepository
}
