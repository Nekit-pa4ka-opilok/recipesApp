package com.example.recipiesapi.data.network

import com.example.recipiesapi.data.network.data.Recipe

object MockData {
    fun getMockRecipes(): List<Recipe> = listOf(
        Recipe(
            title = "Spaghetti Carbonara",
            image = "https://img.spoonacular.com/recipes/664110-556x370.jpg",
            sourceUrl = "https://spoonacular.com/spaghetti-carbonara-664110"
        ),
        Recipe(
            title = "Chicken Curry",
            image = "https://img.spoonacular.com/recipes/649062-556x370.jpg",
            sourceUrl = "https://spoonacular.com/chicken-curry-649062"
        ),
        Recipe(
            title = "Vegetable Soup",
            image = "https://img.spoonacular.com/recipes/123-556x370.jpg",
            sourceUrl = "https://spoonacular.com/vegetable-soup-123"
        ),
        Recipe(
            title = "Margherita Pizza",  // ← Заменил Pancakes
            image = "https://img.spoonacular.com/recipes/715538-556x370.jpg",
            sourceUrl = "https://spoonacular.com/margherita-pizza-715538"
        ),
        Recipe(
            title = "Caesar Salad",
            image = "https://img.spoonacular.com/recipes/789-556x370.jpg",
            sourceUrl = "https://spoonacular.com/caesar-salad-789"
        ),
        // ✅ Новые рецепты
        Recipe(
            title = "Beef Burger",
            image = "https://img.spoonacular.com/recipes/642296-556x370.jpg",
            sourceUrl = "https://spoonacular.com/beef-burger-642296"
        ),
        Recipe(
            title = "Sushi Roll",
            image = "https://img.spoonacular.com/recipes/648520-556x370.jpg",
            sourceUrl = "https://spoonacular.com/sushi-roll-648520"
        ),
        Recipe(
            title = "Chocolate Cake",
            image = "https://img.spoonacular.com/recipes/694957-556x370.jpg",
            sourceUrl = "https://spoonacular.com/chocolate-cake-694957"
        ),
        Recipe(
            title = "Greek Salad",
            image = "https://img.spoonacular.com/recipes/641028-556x370.jpg",
            sourceUrl = "https://spoonacular.com/greek-salad-641028"
        ),
        // Дополнительные варианты рецептов (на замену любым из списка):
        Recipe(
            title = "Tacos",
            image = "https://img.spoonacular.com/recipes/642297-556x370.jpg",
            sourceUrl = "https://spoonacular.com/tacos-642297"
        ),
        Recipe(
            title = "Lasagna",
            image = "https://img.spoonacular.com/recipes/660009-556x370.jpg",
            sourceUrl = "https://spoonacular.com/lasagna-660009"
        ),
        Recipe(
            title = "Shrimp Scampi",
            image = "https://img.spoonacular.com/recipes/648081-556x370.jpg",
            sourceUrl = "https://spoonacular.com/shrimp-scampi-648081"
        ),
        Recipe(
            title = "Mushroom Risotto",
            image = "https://img.spoonacular.com/recipes/648330-556x370.jpg",
            sourceUrl = "https://spoonacular.com/mushroom-risotto-648330"
        ),
        Recipe(
            title = "Cheesecake",
            image = "https://img.spoonacular.com/recipes/694958-556x370.jpg",
            sourceUrl = "https://spoonacular.com/cheesecake-694958"
        )
    )
}