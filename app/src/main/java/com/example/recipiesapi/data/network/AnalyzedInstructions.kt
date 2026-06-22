package com.example.recipiesapi

import com.google.gson.annotations.SerializedName


data class AnalyzedInstructions (

  @SerializedName("name"  ) var name  : String?          = null,
  @SerializedName("steps" ) var steps : ArrayList<Steps> = arrayListOf()

)