package com.example.mytamilisai

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.mytamilisai.ui.screens.MainNavGraph
import com.example.mytamilisai.ui.theme.MyTamilisaiTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MyTamilisaiTheme {
                // A surface container using the 'background' color from the theme
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    MainScreen(modifier = Modifier)
                }
            }
        }
    }
}

@Composable
fun MainScreen(modifier: Modifier) {
    MainNavGraph(modifier)
}

@Preview(showBackground = true)
@Composable
fun MainScreenPreview() {
    MyTamilisaiTheme {
        MainScreen(modifier = Modifier)
    }
}