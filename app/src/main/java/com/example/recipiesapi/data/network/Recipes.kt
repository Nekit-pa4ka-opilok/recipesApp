package com.example.recipiesapi

import com.google.gson.annotations.SerializedName

data class Recipes(
  @SerializedName("id") var id: Int? = null,
  @SerializedName("title") var title: String? = null,
  @SerializedName("image") var image: String? = null,
  @SerializedName("sourceUrl") var sourceUrl: String? = null,
  @SerializedName("imageType") var imageType: String? = null,
  @SerializedName("readyInMinutes") var readyInMinutes: Int? = null,
  @SerializedName("servings") var servings: Int? = null,
  @SerializedName("vegetarian") var vegetarian: Boolean? = null,
  @SerializedName("vegan") var vegan: Boolean? = null,
  @SerializedName("glutenFree") var glutenFree: Boolean? = null,
  @SerializedName("dairyFree") var dairyFree: Boolean? = null,
  @SerializedName("veryHealthy") var veryHealthy: Boolean? = null,
  @SerializedName("cheap") var cheap: Boolean? = null,
  @SerializedName("veryPopular") var veryPopular: Boolean? = null,
  @SerializedName("summary") var summary: String? = null,
  @SerializedName("instructions") var instructions: String? = null,
  @SerializedName("sourceName") var sourceName: String? = null,
  @SerializedName("pricePerServing") var pricePerServing: Double? = null,
  @SerializedName("healthScore") var healthScore: Int? = null,
  @SerializedName("aggregateLikes") var aggregateLikes: Int? = null
)