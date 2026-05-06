package com.ordresot.composetemplate.presentation.navigation.graph

import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.navigation
import com.ordresot.composetemplate.presentation.main.MainScreen
import com.ordresot.composetemplate.presentation.main.MainScreenViewModel
import com.ordresot.composetemplate.presentation.navigation.NavigationEffect
import com.ordresot.composetemplate.presentation.navigation.utils.composableWithoutAnimation

fun NavGraphBuilder.mainNavGraph(
    navController: NavController
) {
    navigation<NavigationEffect.NavigateToMainNavGraph>(
        startDestination = NavigationEffect.NavigateToMainScreen
    ) {
        composableWithoutAnimation<NavigationEffect.NavigateToMainScreen> {
            val mainScreenViewModel: MainScreenViewModel = hiltViewModel()

            MainScreen(
                viewModel = mainScreenViewModel,
                onNavigation = { effect ->
                    when (effect) {
                        /*is NavigationEffect.Somewhere -> {
                            navController.navigate(effect)
                        }*/

                        else -> Unit
                    }
                },
            )
        }
    }
}