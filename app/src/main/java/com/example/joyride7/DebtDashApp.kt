package com.example.joyride7

import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.joyride7.di.AppViewModelProvider
import com.example.joyride7.domain.UserTransactionsViewModel
import com.example.joyride7.ui.screens.AboutScreen
import com.example.joyride7.ui.screens.DashBoardScreen
import com.example.joyride7.ui.screens.SettingsScreen
import com.example.joyride7.ui.screens.UserTransactionsListScreen
import kotlinx.serialization.Serializable

@Serializable
object DashBoard

@Serializable
data class TransactionsListDestination(val userId: Int)

@Serializable
object SettingsDestination

@Serializable
object AboutDestination

@Composable
fun DebtDashApp(modifier: Modifier = Modifier) {
    DebtDashNavHost(modifier = modifier)
}

@Composable
fun DebtDashNavHost(modifier: Modifier = Modifier) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = DashBoard,
        modifier = modifier
    ) {
        composable<DashBoard> {
            DashBoardScreen(
                modifier = Modifier.fillMaxSize(),
                onUserCLick = { userId ->
                    navController.navigate(TransactionsListDestination(userId = userId))
                },
                onNavigate = {
                    navController.navigate(it)
                }
            )
        }

        composable<TransactionsListDestination>(
            enterTransition = {
                this.slideIntoContainer(
                    AnimatedContentTransitionScope.SlideDirection.Left,
                    animationSpec = tween(300)
                )
            },
            popExitTransition = {
                slideOutOfContainer(
                    AnimatedContentTransitionScope.SlideDirection.Right,
                    animationSpec = tween(300)
                )
            }
        ) {
            val transactionsViewModel = viewModel<UserTransactionsViewModel>(
                factory = AppViewModelProvider.Factory
            )
            UserTransactionsListScreen(
                modifier = Modifier.fillMaxSize(),
                userTransactionsViewModel = transactionsViewModel,
                onNavigateBack = {
                    navController.popBackStack()
                },
            )
        }

        composable<SettingsDestination> {
            SettingsScreen(modifier = Modifier.fillMaxSize())
        }

        composable<AboutDestination> {
            AboutScreen(modifier = Modifier.fillMaxSize())
        }

    }

}