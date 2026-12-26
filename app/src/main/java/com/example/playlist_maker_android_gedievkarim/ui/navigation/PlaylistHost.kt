package com.example.playlist_maker_android_gedievkarim.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.playlist_maker_android_gedievkarim.domain.model.Track
import com.example.playlist_maker_android_gedievkarim.ui.details.DetailsScreen
import com.example.playlist_maker_android_gedievkarim.ui.main.MainScreen
import com.example.playlist_maker_android_gedievkarim.ui.search.SearchScreen
import com.example.playlist_maker_android_gedievkarim.ui.setting.SettingsScreen
import com.example.playlist_maker_android_gedievkarim.ui.view_model.SearchViewModel

@Composable
fun PlaylistHost(
    modifier: Modifier = Modifier,
    startDestination: String = Screen.MAIN.name,
    navController: NavHostController,
    searchViewModel: SearchViewModel
) {
    NavHost(
        navController = navController,
        startDestination = startDestination,
        modifier = modifier
    ) {
        composable(Screen.MAIN.name) {
            MainScreen(
                onSearchClick = { navController.navigate(Screen.SEARCH.name) },
                onSettingsClick = { navController.navigate(Screen.SETTINGS.name) }
            )
        }

        composable(Screen.SEARCH.name) {
            SearchScreen(
                searchViewModel = searchViewModel,
                navigateToDetailScreen = { track ->
                    navController.navigate("${Screen.DETAILS.name}/${track.id}")
                },
                navigateBack = { navController.popBackStack() }
            )
        }

        composable(
            route = "${Screen.DETAILS.name}/{trackId}",
            arguments = listOf(navArgument("trackId") { type = NavType.LongType })
        ) { backStackEntry ->
            val trackId = backStackEntry.arguments?.getLong("trackId") ?: 0L
            val track = searchViewModel.findTrackById(trackId)
            if (track != null) {
                DetailsScreen(
                    track = track,
                    onBackClick = { navController.popBackStack() }
                )
            }
        }

        composable(Screen.SETTINGS.name) {
            SettingsScreen(onBackClick = { navController.popBackStack() })
        }
    }
}