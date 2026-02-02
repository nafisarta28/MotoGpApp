package com.motogp.main

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.motogp.R
import com.motogp.data.dummyData
import com.motogp.handler.UiState
import com.motogp.navigation.NavigationItem
import com.motogp.navigation.Screen
import com.motogp.ui.component.MessageView
import com.motogp.ui.screen.detail.DetailScreen
import com.motogp.ui.screen.driver.DriverScreen
import com.motogp.ui.screen.favorite.FavoriteScreen
import com.motogp.ui.screen.profile.ProfileScreen
import com.motogp.ui.theme.Brown
import com.motogp.ui.theme.DarkBrown
import com.motogp.ui.theme.LightBrown

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MotoGpApp(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController()
) {
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route
    val viewModel: MainViewModel = hiltViewModel()

    viewModel.uiState.collectAsState(initial = UiState.Loading).value.let { uiState ->
        when (uiState) {
            is UiState.Loading -> {
                viewModel.getFirstimeUser()
            }

            is UiState.Success -> {
                if (uiState.data == null || uiState.data) {
                    viewModel.saveFirsttimeUser(false)
                    viewModel.insertDrivers(dummyData)
                } else {
                    MessageView(message = stringResource(R.string.error_occured), image = R.drawable.img_error)
                }

                Scaffold(
                    bottomBar = {
                        if (currentRoute != Screen.DetailDriver.route) {
                            BottomBar(navController = navController)
                        }
                    },
                    modifier = modifier,
                ) { innerPadding ->

                    NavHost(
                        navController = navController,
                        startDestination = Screen.Driver.route,
                        modifier = Modifier.padding(innerPadding)
                    ) {
                        composable(Screen.Driver.route) {
                            DriverScreen(onNavigateToDetail = { driverId ->
                                navController.navigate(Screen.DetailDriver.createRoute(driverId))
                            })
                        }

                        composable(Screen.Favorite.route) {
                            FavoriteScreen(onNavigateToDetail = { driverId ->
                                navController.navigate(Screen.DetailDriver.createRoute(driverId))

                            })
                        }

                        composable(Screen.Profile.route) {
                            ProfileScreen()
                        }

                        composable(
                            route = Screen.DetailDriver.route,
                            arguments = listOf(navArgument("driverId") { type = NavType.IntType})
                        ){
                            val id = it.arguments?.getInt("driverId") ?: 0
                            DetailScreen(
                                driverId = id,
                                onNavigateBack = {
                                    navController.navigateUp()
                                }
                            )
                        }

                    }
                }
            }

            is UiState.Error -> {
                MessageView(message = stringResource(R.string.error_occured), image = R.drawable.img_error)
            }
        }
    }


}

@Composable
private fun BottomBar(
    navController: NavHostController,
    modifier: Modifier = Modifier,
) {
    BottomAppBar(
        containerColor = DarkBrown,
        contentColor = Color.Yellow,
        modifier = modifier,
    ) {
        val navBackStackEntry by navController.currentBackStackEntryAsState()
        val currentRoute = navBackStackEntry?.destination?.route

        val navigationItems = listOf(
            NavigationItem(
                title = "Driver",
                icon = Icons.Default.Home,
                screen = Screen.Driver,
            ),
            NavigationItem(
                title = "Favorite",
                icon = Icons.Default.Favorite,
                screen = Screen.Favorite
            ),
            NavigationItem(
                title = "Profile",
                icon = Icons.Default.Person,
                screen = Screen.Profile
            )
        )

        navigationItems.map { navItem ->
            NavigationBarItem(
                icon = {
                    Icon(
                        imageVector = navItem.icon,
                        contentDescription = navItem.title
                    )
                },
                label = { Text(navItem.title) },
                selected = currentRoute == navItem.screen.route,
                onClick = {
                    navController.navigate(navItem.screen.route) {
                        popUpTo(navController.graph.findStartDestination().id) {
                            saveState = true
                        }
                        restoreState = true
                        launchSingleTop = true
                    }
                },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = LightBrown,
                    selectedTextColor = LightBrown,
                    indicatorColor = Brown,
                    unselectedIconColor = LightBrown,
                    unselectedTextColor = LightBrown
                )
            )
        }

    }
}