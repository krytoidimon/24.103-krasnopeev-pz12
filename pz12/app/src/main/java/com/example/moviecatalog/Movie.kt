package com.example.moviecatalog

/** Модель фильма. */
data class Movie(
    val id: Int,
    val title: String,
    val year: Int,
    val rating: Double,
    val genre: String,
    val description: String
)
