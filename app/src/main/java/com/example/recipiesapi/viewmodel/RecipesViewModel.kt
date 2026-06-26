package com.example.recipiesapi.viewmodel

import androidx.compose.runtime.*
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.recipiesapi.data.network.data.Recipe
import com.example.recipiesapi.data.network.data.RecipesApplication
import com.example.recipiesapi.data.network.data.RecipesRepository
import kotlinx.coroutines.launch
import retrofit2.HttpException
import java.io.IOException
import java.net.SocketTimeoutException

sealed interface RecipesUiState{
    data class Success(val getRandomRecipesList: List<Recipe>) : RecipesUiState
    object Error: RecipesUiState
    object Loading: RecipesUiState
}

class RecipesViewModel(private val recipesRepository: RecipesRepository) : ViewModel() {
    var recipesUiState: RecipesUiState by mutableStateOf(RecipesUiState.Loading)
    private set
    init {
        getRecipes()
    }

    fun getRecipes(number: Int = 1, includeTags: String = "vegan", excludeTags: String = "glutenFree", includeNutrition: Boolean = true){
        viewModelScope.launch {
            recipesUiState = RecipesUiState.Loading
            recipesUiState = try {
                val result = recipesRepository.getRecipes(
                    number,
                    includeTags,
                    excludeTags,
                    includeNutrition
                )

                if (result.isNotEmpty()) {
                    RecipesUiState.Success(result)
                } else {
                    // ← Если список пустой, возможно ошибка
                    RecipesUiState.Error
                }
            } catch (e: SocketTimeoutException) {
                // ← Специальная обработка таймаута
                e.printStackTrace()
                RecipesUiState.Error
            } catch (e: IOException) {
                e.printStackTrace()
                RecipesUiState.Error
            } catch (e: HttpException) {
                e.printStackTrace()
                RecipesUiState.Error
            } catch (e: Exception) {
                e.printStackTrace()
                RecipesUiState.Error
            }
        }
    }
    companion object{
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val application = (this[APPLICATION_KEY] as RecipesApplication)
                val recipesRepository = application.container.recipesRepository
                RecipesViewModel(recipesRepository = recipesRepository)
            }
        }
    }
}

