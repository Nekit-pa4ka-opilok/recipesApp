package com.example.recipiesapi.data.network

import com.example.recipiesapi.RandomRecipesList
import retrofit2.http.GET
import retrofit2.http.Query

interface RecipesService {
    @GET("random")
    suspend fun getRandomRecipes(
        @Query("number") number: Int = 1,
        @Query("include-tags") includeTags: String? = null,
        @Query("exclude-tags") excludeTags: String? = null,
        @Query("includeNutrition") includeNutrition: Boolean? = null,
        @Query("apiKey") apiKey: String = "d22b4028cb24445681099a184c59f556"
    ): RandomRecipesList
}