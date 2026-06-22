package com.example.recipiesapi.data.network.data

import com.example.recipiesapi.data.network.RecipesService
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

interface AppContainer{
    val recipesRepository: RecipesRepository
}

class DefaultAppContainer() : AppContainer{
    private val BASE_URL = "https://api.spoonacular.com/recipes/"

    private val retrofit: Retrofit = Retrofit.Builder() // создаем экземпляр retrofit и начинаем конфигурацию через builder
        .addConverterFactory(GsonConverterFactory.create()) // автоматически переводим объект из json в kotlin через gson
        .baseUrl(BASE_URL) // ставим базовую ссылку
        .build() // в конце всегда собираем готовый объект

    private val retrofitService: RecipesService by lazy { // by lazy значит, что переменная создастся только после первого обращения к ней
        retrofit.create(RecipesService::class.java) // ретрофит обращается к интерфейсу
    }

    override val recipesRepository: RecipesRepository by lazy {
        NetworkRecipesRepository(retrofitService) // это DI, передаем сервис извне в репозиторий
    }
}