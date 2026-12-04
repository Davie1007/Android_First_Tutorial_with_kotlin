package com.example.android_first_tutorial_with_kotlin

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.android_first_tutorial_with_kotlin.presentation.screens.homescreen.HomeScreen
import com.example.android_first_tutorial_with_kotlin.presentation.theme.Android_First_Tutorial_with_kotlinTheme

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

