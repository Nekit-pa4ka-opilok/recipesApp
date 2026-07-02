package com.example.recipiesapi.viewmodel

import androidx.compose.runtime.*
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.recipiesapi.data.network.MockData
import com.example.recipiesapi.data.network.data.Recipe
import com.example.recipiesapi.data.network.data.RecipesApplication
import com.example.recipiesapi.data.network.data.RecipesRepository
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import retrofit2.HttpException
import java.io.IOException
import java.net.SocketTimeoutException

enum class SearchWidgetState{
    OPENED,
    CLOSED
}
sealed interface RecipesUiState{
    data class Success(val getRandomRecipesList: List<Recipe>) : RecipesUiState
    object Error: RecipesUiState
    object Loading: RecipesUiState
}

class RecipesViewModel(private val recipesRepository: RecipesRepository) : ViewModel() {
    var recipesUiState: RecipesUiState by mutableStateOf(RecipesUiState.Loading)
    private set

    // ПЕРЕМЕННЫЕ ДЛЯ ПОИСКА //////////////////////////////////////////////////
    private val _searchWidgetState: MutableState<SearchWidgetState> =
        mutableStateOf(SearchWidgetState.CLOSED)
    val searchWidgetState: State<SearchWidgetState> = _searchWidgetState

    private val _searchTextState: MutableState<String> =
        mutableStateOf("")
    val searchTextState: State<String> = _searchTextState

    fun updateSearchWidgetState(newValue: SearchWidgetState){
        _searchWidgetState.value = newValue
    }
    fun updateSearchTextState(newValue: String){
        _searchTextState.value = newValue
    }
    // /////////////////////////////////////////////////////

    private val useMockData = true  // ← Временно true

    init {
        getRecipes()
    }

    fun getRecipes(number: Int = 10, includeTags: String = "vegan", excludeTags: String = "glutenFree", includeNutrition: Boolean = true){
        viewModelScope.launch {
            if (useMockData) {
                delay(500)  //  Имитация загрузки
                recipesUiState = RecipesUiState.Success(MockData.getMockRecipes())
                return@launch
            }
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
                    //  Если список пустой, возможно ошибка
                    RecipesUiState.Error
                }
            } catch (e: SocketTimeoutException) {
                //  Специальная обработка таймаута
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