package com.example.recipiesapi.presentation.screens.home

import android.annotation.SuppressLint
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SearchBar
import androidx.compose.material3.SearchBarDefaults.InputField
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.geometry.center
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RadialGradientShader
import androidx.compose.ui.graphics.Shader
import androidx.compose.ui.graphics.ShaderBrush
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.recipiesapi.R
import com.example.recipiesapi.presentation.elements.ClosedAppBar
import com.example.recipiesapi.presentation.elements.OpenedAppBar
import com.example.recipiesapi.presentation.elements.RecipeGridScreen
import com.example.recipiesapi.presentation.screens.Error.ErrorScreen
import com.example.recipiesapi.presentation.screens.loading.LoadingScreen
import com.example.recipiesapi.viewmodel.RecipesUiState
import com.example.recipiesapi.viewmodel.RecipesViewModel
import kotlin.math.max

@OptIn(ExperimentalMaterial3Api::class)
@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun HomeScreen(
    recipesUiState: RecipesUiState,
    retryAction: () -> Unit,
    modifier: Modifier
){
    var queryText by remember {
        mutableStateOf("")
    }
    Scaffold(
        topBar =
            {
            TopAppBar(title = {Text("Tasty Tips", fontSize = 19.sp)},
            colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.DarkGray,
                titleContentColor = Color.LightGray))
        }
    )
    { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .radialGradientScrim(Color(0xFFFF792C).copy(alpha = 0.25f))
        ) {
            Text(
                buildAnnotatedString {
                    withStyle(SpanStyle(fontWeight = FontWeight.Bold, fontSize = 22.sp)) {
                        append("Hello")
                    }
                    withStyle(SpanStyle(fontWeight = FontWeight.Bold, fontSize = 22.sp, color = Color(
                        0xFF25CCBC
                    )
                    )) {
                        append(" Foodie!")
                    }
                },
                modifier = Modifier.padding(start = 20.dp, top = 100.dp))

//            SearchBar(
//                modifier = Modifier
//                    .padding(innerPadding)
//                    .align(Alignment.CenterHorizontally)
//                ,
//                inputField = {
//                    InputField(
//                        query = queryText,
//                        onQueryChange = { queryText = it },
//                        onSearch = {},
//                        expanded = false,
//                        onExpandedChange = {},
//                        enabled = true,
//                        placeholder = {Text("Search Recipe")},
//                        leadingIcon = {
//                            Icon(painterResource(id = R.drawable.ic_search),
//                                contentDescription = null)
//                        },
//                        interactionSource = null
//                    )
//                },
//                expanded = false,
//                onExpandedChange = {},
//                shadowElevation = 11.dp
//            ){}
            ClosedAppBar {  }
            OpenedAppBar(
                "search",
                onTextChange = { },
                onCloseClicked = { },
                onSearchClicked = { }
            )
            Text("recipes")
            when(recipesUiState){
                is RecipesUiState.Loading -> LoadingScreen(modifier)
                is RecipesUiState.Success -> {RecipeGridScreen(
                    recipes = recipesUiState.getRandomRecipesList,
                    modifier = modifier
                )}
                is RecipesUiState.Error -> ErrorScreen(retryAction, modifier)
            }
        }
    }
}
fun Modifier.radialGradientScrim(color: Color): Modifier {
    val radialGradient = object : ShaderBrush() {
        override fun createShader(size: Size): Shader {
            val largerDimension = max(size.height, size.width)
            return RadialGradientShader(
                center = size.center.copy(y = size.height / 4),
                colors = listOf(color, Color.Transparent),
                radius = largerDimension / 2,
                colorStops = listOf(0f, 0.9f),
            )
        }
    }
    return this.background(radialGradient)
}
@Preview(showBackground = true)
@Composable
fun PrevHome(){
    val recipesViewModel: RecipesViewModel =
        viewModel(factory = RecipesViewModel.Factory)
    HomeScreen(
        recipesUiState = recipesViewModel.recipesUiState,
        retryAction = {},
        modifier = Modifier
    )
}