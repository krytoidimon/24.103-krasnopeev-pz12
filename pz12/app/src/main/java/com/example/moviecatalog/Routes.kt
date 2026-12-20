package com.example.moviecatalog

import kotlinx.serialization.Serializable

/** Типобезопасные маршруты: без аргументов - object, с аргументами - data class. */

@Serializable
object HomeRoute

@Serializable
data class DetailRoute(val movieId: Int)

@Serializable
object FavoritesRoute
