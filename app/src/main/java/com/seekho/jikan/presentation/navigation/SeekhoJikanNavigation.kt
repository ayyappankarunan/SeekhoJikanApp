package com.seekho.jikan.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import androidx.navigation.NavType
import com.seekho.jikan.presentation.screens.AnimeListScreen
import com.seekho.jikan.presentation.screens.AnimeDetailScreen

@Composable
fun SeekhoJikanNavigation(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = "anime_list",
        modifier = modifier
    ) {
        composable("anime_list") {
            AnimeListScreen(
                onAnimeClick = { anime ->
                    navController.navigate("anime_detail/${anime.malId}")
                }
            )
        }
        
        composable(
            route = "anime_detail/{animeId}",
            arguments = listOf(navArgument("animeId") { type = NavType.IntType })
        ) { backStackEntry ->
            val animeId = backStackEntry.arguments?.getInt("animeId") ?: return@composable
            AnimeDetailScreen(
                animeId = animeId,
                onBackClick = { navController.popBackStack() }
            )
        }
    }
}