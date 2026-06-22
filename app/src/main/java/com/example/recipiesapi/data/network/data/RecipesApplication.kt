package com.example.recipiesapi.data.network.data

import android.app.Application

class RecipesApplication : Application() {
    lateinit var container: AppContainer
    override fun onCreate() {
        super.onCreate()
        container = DefaultAppContainer() // контейнер создается и хранится здесь на протяжении всего жц приложения
    }
}