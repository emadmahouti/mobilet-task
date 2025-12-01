package com.emad.task.application.presentation.graph

import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import androidx.navigation.NavGraph
import androidx.navigation.createGraph
import com.emad.task.features.home.presentation.homeScreenNavDestination

@Composable
fun mainGraph(navController: NavController, startDestination: Any): NavGraph {
    return navController.createGraph(startDestination= startDestination) {
        this.homeScreenNavDestination()
    }
}