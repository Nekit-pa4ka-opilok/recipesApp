package com.example.recipiesapi

import com.google.gson.annotations.SerializedName


data class Temperature (

  @SerializedName("number" ) var number : Int?    = null,
  @SerializedName("unit"   ) var unit   : String? = null

)