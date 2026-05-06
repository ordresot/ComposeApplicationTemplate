package com.ordresot.composetemplate.presentation.navigation.graph

import android.annotation.SuppressLint
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import com.ordresot.composetemplate.presentation.navigation.NavigationEffect

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun RootNavGraph(
    startDestination: NavigationEffect,
) {
    val navController = rememberNavController()

    Scaffold(
        contentWindowInsets = WindowInsets(0.dp),
        containerColor = Color.White
    ) {
        NavHost(
            navController = navController,
            startDestination = startDestination,
        ) {
            mainNavGraph(navController)
        }
    }
}