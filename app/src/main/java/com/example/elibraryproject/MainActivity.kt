package com.example.elibraryproject


import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.rememberNavController
import com.example.elibraryproject.data.api.ApiClient
import com.example.elibraryproject.data.repository.BookRepository
import com.example.elibraryproject.ui.components.BottomBar
import com.example.elibraryproject.ui.navigation.AppNavGraph
import com.example.elibraryproject.viewmodel.BookViewModel
import com.example.elibraryproject.viewmodel.BookViewModelFactory
import com.example.elibraryproject.viewmodel.DetailViewModel
import com.example.elibraryproject.viewmodel.DetailViewModelFactory
import androidx.compose.ui.Modifier
import androidx.compose.material3.Scaffold

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {

            val navController = rememberNavController()

            val api = ApiClient.openLibraryApi
            val repo = BookRepository(api)

            // MAIN VIEWMODEL
            val bookVm: BookViewModel = viewModel(
                factory = BookViewModelFactory(repo)
            )

            // DETAIL VIEWMODEL
            val detailVm: DetailViewModel = viewModel(
                factory = DetailViewModelFactory(repo)
            )

            Scaffold(
                bottomBar = {
                    BottomBar(navController)
                }
            ) { innerPadding ->

                AppNavGraph(
                    navController = navController,
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding),
                    detailViewModel = detailVm,
                    bookViewModel = bookVm
                )
            }
        }
    }
}
