package com.example.elibraryproject.viewmodel

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.example.elibraryproject.data.model.BookDoc
import com.example.elibraryproject.data.repository.BookRepository

class DetailViewModel(private val repo: BookRepository) : ViewModel() {

    var bookDetail = mutableStateOf<BookDoc?>(null)
        private set

    fun loadDummyDetail(key: String) {
        val data = repo.getBookDetailDummy(key)
        bookDetail.value = data
    }
}
