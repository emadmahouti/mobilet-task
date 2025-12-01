package com.emad.task.features.home.presentation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.emad.task.features.home.presentation.ui.WalletScreen
import kotlinx.serialization.Serializable

fun NavGraphBuilder.homeScreenNavDestination() {
    composable<HomeDestination> {
        WalletScreen()
    }
}

@Serializable
object HomeDestination