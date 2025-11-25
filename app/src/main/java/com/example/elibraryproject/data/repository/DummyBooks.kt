package com.example.elibraryproject.data.repository

import com.example.elibraryproject.data.model.BookDoc

val dummyBooks = listOf(
    BookDoc(
        key = "/books/OL123M",
        title = "Dummy Book",
        author_name = listOf("Unknown Author"),
        cover_i = null
    ),
    BookDoc(
        key = "/books/OL456M",
        title = "Another Dummy Book",
        author_name = listOf("Second Author"),
        cover_i = 82345
    )

)
