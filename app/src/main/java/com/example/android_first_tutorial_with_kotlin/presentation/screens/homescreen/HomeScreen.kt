package com.example.android_first_tutorial_with_kotlin.presentation.screens.homescreen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.android_first_tutorial_with_kotlin.R
import com.example.android_first_tutorial_with_kotlin.models.Product
import com.example.android_first_tutorial_with_kotlin.presentation.ui_components.BottomNavBar

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun HomeScreen() {

    val location = "Kayole, Nairobi"

    Scaffold(
        bottomBar = {
            BottomNavBar()
        }
    ){ innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(1f/3f)
                .background(
                    brush = Brush.linearGradient(
                        colors = listOf(
                            Color(0xFF303030),
                            Color(0xFF1F1F1F),
                                Color(0xFF121212)
                        )
                    )
                )

        )

        Column(
            modifier = Modifier
                .fillMaxSize().
                padding(16.dp).padding(innerPadding)
        ){


            val products = listOf(
                Product(1, "Espresso", "Strong and Rich", 500.00, R.drawable.espresso),
                Product(2, "Latte", "Smooth and creamy", 600.00, R.drawable.latte),
                Product(3, "Cappuccino", "With chocolate", 400.00, R.drawable.cappucino),
                Product(4, "Mocha", "With cocoa flavor", 700.00, R.drawable.mocha),
                Product(5, "Macchiato", "Bold and milky", 450.00, R.drawable.macchiato),
                Product(6, "Flat White", "Velvety smooth", 700.00, R.drawable.flatwhite),
                Product(7, "Iced Mocha", "Refreshing and rich", 480.00, R.drawable.icedmocha)
            )

            ProductsGrid(products = products){
                Text(
                    text = "Location",
                    color = Color.Gray,
                    fontSize =  14.sp
                )

                Spacer(modifier = Modifier.height(4.dp))

                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text=location,
                        color=Color.White,
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 16.sp
                    )
                    Icon(imageVector = Icons.Default.KeyboardArrowDown, contentDescription = "Change Location", tint = Color.White )
                }

                Spacer(modifier = Modifier.height(30.dp))

                SearchBar()

                Spacer(modifier = Modifier.height(30.dp))

                Image(
                    painter = painterResource(R.drawable.promo),
                    contentDescription = "Home banner",
                )

                Spacer(modifier = Modifier.height(16.dp))

                HomeScreenCategories()
            }

        }

    }

}