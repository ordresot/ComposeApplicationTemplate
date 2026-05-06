package com.ordresot.composetemplate.presentation.navigation

import kotlinx.serialization.Serializable

sealed interface NavigationEffect {

    @Serializable
    data object NavigateToMainNavGraph : NavigationEffect

    @Serializable
    data object NavigateToMainScreen : NavigationEffect

}