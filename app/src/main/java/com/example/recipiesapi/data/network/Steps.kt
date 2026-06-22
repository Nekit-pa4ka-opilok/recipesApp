package com.example.recipiesapi

import com.google.gson.annotations.SerializedName


data class Steps (

  @SerializedName("number"      ) var number      : Int?                 = null,
  @SerializedName("step"        ) var step        : String?              = null,
  @SerializedName("ingredients" ) var ingredients : ArrayList<String>    = arrayListOf(),
  @SerializedName("equipment"   ) var equipment   : ArrayList<Equipment> = arrayListOf()

)