package com.example.callendar.ui

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object AddTime : Screen("add_time/{symbol}/{season}/{id}") {
        fun createRoute(symbol: String, season: String, id: Int) = "add_time/$symbol/$season/$id"
    }
    object WebView : Screen("webview/{url}") {
        fun createRoute(url: String) = "webview/$url"
    }
    object NoLink : Screen("no_link")
}

@Composable
fun CallendarNavHost(
    navController: NavHostController = rememberNavController()
) {
    NavHost(
        navController = navController,
        startDestination = Screen.Home.route
    ) {
        composable(Screen.Home.route) {
            NovaContentView(
                onNavigateToAddTime = { symbol, season, id ->
                    navController.navigate(Screen.AddTime.createRoute(symbol, season, id))
                },
                onNavigateToWebView = { url ->
                    navController.navigate(Screen.WebView.createRoute(url))
                },
                onNavigateToNoLink = {
                    navController.navigate(Screen.NoLink.route)
                }
            )
        }
        
        composable(
            route = Screen.AddTime.route,
            arguments = listOf(
                navArgument("symbol") { type = NavType.StringType },
                navArgument("season") { type = NavType.StringType },
                navArgument("id") { type = NavType.IntType }
            )
        ) { backStackEntry ->
            val symbol = backStackEntry.arguments?.getString("symbol") ?: ""
            val season = backStackEntry.arguments?.getString("season") ?: ""
            val id = backStackEntry.arguments?.getInt("id") ?: 0
            
            AddTimeScreen(
                stockSymbol = symbol,
                callSeason = season,
                databaseId = id,
                onNavigateBack = { navController.popBackStack() }
            )
        }
        
        composable(
            route = Screen.WebView.route,
            arguments = listOf(
                navArgument("url") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val url = backStackEntry.arguments?.getString("url") ?: ""
            WebViewScreen(
                url = url,
                onNavigateBack = { navController.popBackStack() }
            )
        }
        
        composable(Screen.NoLink.route) {
            NoLinkScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }
    }
}