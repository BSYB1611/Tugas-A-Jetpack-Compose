package com.tyo.perpustakaanmini.data

import com.tyo.perpustakaanmini.model.Book

val sampleBooks = listOf(
    Book(
        id = "B001",
        title = "Pemrograman Android dengan Jetpack Compose",
        author = "Erma Suryani",
        category = "Teknologi",
        stock = 5
    ),
    Book(
        id = "B002",
        title = "Dasar-Dasar Kotlin Modern",
        author = "Budi Raharjo",
        category = "Pemrograman",
        stock = 3
    ),
    Book(
        id = "B003",
        title = "Struktur Data dan Algoritma",
        author = "Rinaldi Munir",
        category = "Ilmu Komputer",
        stock = 4
    ),
    Book(
        id = "B004",
        title = "Desain Antarmuka Pengguna (UI/UX)",
        author = "Don Norman",
        category = "Desain",
        stock = 2
    ),
    Book(
        id = "B005",
        title = "Basis Data Relasional dan SQL",
        author = "Abdul Kadir",
        category = "Basis Data",
        stock = 6
    )
)