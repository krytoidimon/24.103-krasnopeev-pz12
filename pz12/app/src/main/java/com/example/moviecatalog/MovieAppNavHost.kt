package com.example.moviecatalog

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.moviecatalog.ui.screens.DetailScreen
import com.example.moviecatalog.ui.screens.FavoritesScreen
import com.example.moviecatalog.ui.screens.HomeScreen

@Composable
fun MovieAppNavHost() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = HomeRoute) {

        composable<HomeRoute> {
            HomeScreen(
                onMovieClick = { movieId ->
                    navController.navigate(DetailRoute(movieId))
                },
                onFavoritesClick = {
                    navController.navigate(FavoritesRoute)
                }
            )
        }

        composable<DetailRoute> { backStackEntry ->
            val route: DetailRoute = backStackEntry.toRoute()
            DetailScreen(
                movieId = route.movieId,
                onBack = { navController.popBackStack() }
            )
        }

        composable<FavoritesRoute> {
            FavoritesScreen(
                onMovieClick = { movieId ->
                    navController.navigate(DetailRoute(movieId))
                },
                onBack = { navController.popBackStack() }
            )
        }
    }
}
