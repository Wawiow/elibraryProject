package com.example.elibraryproject.data.repository

import com.example.elibraryproject.data.api.OpenLibraryApi
import com.example.elibraryproject.data.model.BookDoc
import com.example.elibraryproject.data.repository.dummyBooks


class BookRepository(
    private val api: OpenLibraryApi
) {

    suspend fun searchBooks(query: String): List<BookDoc> {
        val response = api.searchBooks(query)
        return response.docs
    }

    //detail dummy
    fun getBookDetailDummy(key: String): BookDoc? {
        return dummyBooks.find { it.key == key }
    }
}
