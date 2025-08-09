package com.example.mytamilisai.ui.screens

import android.annotation.SuppressLint
import android.widget.Toast
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.navigation.NavHostController
import com.example.mytamilisai.R
import com.example.mytamilisai.storage.DataManager
import kotlinx.coroutines.delay

@SuppressLint("RememberReturnType")
@Composable
fun SplashScreen(navController: NavHostController) {
    val context = LocalContext.current

    val userAuthData = DataManager(context)
    val savedEmail = userAuthData.userToken.collectAsState(initial = "")
    val alpha = remember{
        Animatable(0f)
    }

    LaunchedEffect(key1 = true, block = {
        alpha.animateTo(1f, animationSpec = tween(1000))
        delay(1000)

        if (savedEmail.value.isNullOrEmpty()){
            navController.navigate("login")
        }else{
            Toast.makeText(context, "Data Exists", Toast.LENGTH_SHORT).show()
        }
    })
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF7A4F66)),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally

    ) {
        Image(
            modifier = Modifier.alpha(alpha.value),
            painter = painterResource(id = R.drawable.listening_headphone),
            contentDescription = null
        )
    }

}