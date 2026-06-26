package com.example.recipiesapi

import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.recipiesapi.presentation.navigation.Home
import com.example.recipiesapi.presentation.navigation.Navigation
import com.example.recipiesapi.presentation.screens.home.HomeScreen
import com.example.recipiesapi.viewmodel.RecipesViewModel

@Composable
fun App(
    modifier: Modifier
){
    val recipesViewModel: RecipesViewModel =
        viewModel(factory = RecipesViewModel.Factory)
    val backStack = remember { mutableStateListOf<Any>(Home) }
    Navigation(backStack)

    HomeScreen(
        recipesUiState = recipesViewModel.recipesUiState,
        retryAction = { recipesViewModel.getRecipes() },
        modifier = Modifier
    )
}