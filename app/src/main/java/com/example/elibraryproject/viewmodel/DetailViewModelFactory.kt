package com.example.elibraryproject.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.elibraryproject.data.repository.BookRepository

class DetailViewModelFactory(
    private val repo: BookRepository
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return DetailViewModel(repo) as T
    }
}
