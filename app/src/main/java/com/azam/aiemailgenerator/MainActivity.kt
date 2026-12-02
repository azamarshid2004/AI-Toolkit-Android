package com.azam.aiemailgenerator

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.azam.aiemailgenerator.presentation.navigation.AppNavGraph
import com.azam.aiemailgenerator.ui.theme.AIEmailGeneratorTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AIEmailGeneratorTheme {
                AppNavGraph()
            }
        }
    }
}