package com.example.android_first_tutorial_with_kotlin

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.android_first_tutorial_with_kotlin.screens.homescreen.HomeScreen
import com.example.android_first_tutorial_with_kotlin.screens.welcomescreen.WelcomeScreen
import com.example.android_first_tutorial_with_kotlin.ui.theme.Android_First_Tutorial_with_kotlinTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Android_First_Tutorial_with_kotlinTheme() {
                HomeScreen()
            }
        }
    }
}

