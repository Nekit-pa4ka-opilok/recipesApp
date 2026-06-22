package com.example.recipiesapi

import com.google.gson.annotations.SerializedName


data class RandomRecipesList (

  @SerializedName("recipes" ) var recipes : ArrayList<Recipes> = arrayListOf()

)