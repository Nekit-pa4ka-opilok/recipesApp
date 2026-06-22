package com.example.recipiesapi

import com.google.gson.annotations.SerializedName


data class Equipment (

  @SerializedName("id"            ) var id            : Int?         = null,
  @SerializedName("name"          ) var name          : String?      = null,
  @SerializedName("localizedName" ) var localizedName : String?      = null,
  @SerializedName("image"         ) var image         : String?      = null,
  @SerializedName("temperature"   ) var temperature   : Temperature? = Temperature()

)