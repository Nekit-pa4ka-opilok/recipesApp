package com.example.recipiesapi.presentation.navigation

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.ui.NavDisplay
import com.example.recipiesapi.presentation.screens.home.HomeScreen
import com.example.recipiesapi.viewmodel.RecipesViewModel

data object Home // объект для экрана дома
data class Product(val id: String) // класс для id-фицирования экранов (при переходе на продукт передается его id)

@Composable
fun Navigation(backStack: MutableList<Any>){
    val backStack = backStack // создаем список, последний элемент является текущим экраном

    val recipesViewModel: RecipesViewModel = viewModel(factory = RecipesViewModel.Factory)

    NavDisplay( // composable-элемент, отображает последний элемент в списке backstack
        backStack = backStack, // каждый раз, когда бекстек меняется, перерисовывается экран
        onBack = { backStack.removeLastOrNull() }, // callBack, вызывается при нажатии на кнопку "назад"
        entryProvider = { route -> // принимает роут и возвращает NavEntry - контейнер с контентом для этого маршрута
            when(route){
                is Home -> {
                    NavEntry(route) { HomeScreen(
                        recipesUiState = recipesViewModel.recipesUiState,
                        retryAction = { recipesViewModel.getRecipes() },
                        modifier = Modifier
                    ) }
                }
                is Product -> NavEntry(route){ Text(route.id) }
                else -> NavEntry(Unit) {Text("Unknown Route")} //fallback - защита от ошибок
            }
        }
    )
}