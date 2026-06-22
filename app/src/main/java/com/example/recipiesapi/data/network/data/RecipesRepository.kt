package com.example.recipiesapi.data.network.data

import com.example.recipiesapi.Recipes
import com.example.recipiesapi.data.network.RecipesService

interface RecipesRepository {
    suspend fun getRecipes(number: Int, includeTags: String?, excludeTags: String?, includeNutrition: Boolean?): List<Recipe> // функция-контракт
}

class NetworkRecipesRepository(
    private val recipesService: RecipesService
) : RecipesRepository {
    override suspend fun getRecipes(
        number: Int,
        includeTags: String?,
        excludeTags: String?,
        includeNutrition: Boolean?
    ): List<Recipe> = recipesService.getRandomRecipes(number, includeTags, excludeTags, includeNutrition).recipes.map { item ->
        Recipe(
            title = item.title,
            image = item.image,
            sourceUrl = item.sourceUrl
        )
    }
}

