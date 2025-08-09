@file:Suppress("DEPRECATION")

package com.example.mytamilisai.ui.screens

import android.os.Build
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Stable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.DefaultShadowColor
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.mytamilisai.R
import com.example.mytamilisai.ui.screens.shadowProperties.shadowHigh
import com.example.mytamilisai.ui.theme.dimens

@Stable
fun Modifier.shadow(
    elevation: Dp,
    shape: Shape = RoundedCornerShape(0.dp),
    clip: Boolean = elevation > 0.dp,
    ambientColor: Color = DefaultShadowColor,
    spotColor: Color = DefaultShadowColor,
) {
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Login(navController: NavHostController, modifier: Modifier) {
    val colorStops = arrayOf(
        0f to Color(0xFFD5BAAB),
        0.7f to Color(0xFF4B2E3E),
        1f to Color(0x69170A29)
    )

    Column(
        modifier = Modifier
            .verticalScroll(rememberScrollState())
            .fillMaxSize()
            .background(Brush.verticalGradient(colorStops = colorStops))
            .padding(top = 10.dp, bottom = 10.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Column {
            Spacer(modifier = Modifier.height(MaterialTheme.dimens.spacer_img))
            Image(
                painter = painterResource(id = R.drawable.wireless_headphones),
                contentDescription = null,
                Modifier.size(121.dp)
            )
            Spacer(modifier = Modifier.height(MaterialTheme.dimens.spacer_img))
        }

        val conditionalShadow = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q){
            modifier
                .shadowHigh(
                    Color.Black,
                    borderRadius = 5f.dp,
                    offsetX = 1f.dp,
                    offsetY = 1f.dp,
                    spread = 12f.dp,
                    blurRadius = 50f.dp
                )
                .clip(RoundedCornerShape(23f.dp))
                .background(Color.White)
        }else{
            modifier
                .shadow(
                    elevation = 20.dp,
                    spotColor = Color.Black,
                    ambientColor = Color.Black,
                    shape = RoundedCornerShape(10.dp)
                )
                .clip(shape = RoundedCornerShape(20.dp))
                .background(Color.White, shape = RoundedCornerShape(20.dp))
        }

        Column(
            conditionalShadow
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            Color(0xFF66344F),
                            Color(0xFF130A0E)
                        )
                    ), shape = RoundedCornerShape(15.dp)
                )
                .border(1.dp, SolidColor(Color(0xFF824D6A)), shape = RoundedCornerShape(23.dp)),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            var userName by remember{
                mutableStateOf("")
            }
            var userPassword by remember{
                mutableStateOf("")
            }
            Spacer(modifier = Modifier.height(10.dp))
            Text(text = "Tamilisai",
                fontSize = MaterialTheme.dimens.extra_large,
                color = Color(0xFFFBE4D8)
                    )
            Text(text = "Login",
                fontSize = 24.sp,
                color = Color(0xFFDFB6B2)
            )
            Spacer(modifier = Modifier.height(20.dp))
            OutlinedTextField(
                modifier = Modifier
                    .fillMaxWidth(MaterialTheme.dimens.textfield)
                    .height(55.dp)
                    .padding(start = 15.dp, end = 15.dp),
                value = userName,
                onValueChange = {
                    userName = it
                },
                shape = RoundedCornerShape(15.dp),
                colors = TextFieldDefaults.outlinedTextFieldColors(
                    containerColor = Color(0xFFFBE4D8),
                    unfocusedBorderColor = Color(0xFFCCCCCC),
                    focusedBorderColor = Color.Black,
                    focusedTextColor = Color.Black
                ),

            )

            Spacer(modifier = Modifier.height(20.dp))
            OutlinedTextField(
                modifier = Modifier
                    .fillMaxWidth(MaterialTheme.dimens.textfield)
                    .height(55.dp)
                    .padding(start = 15.dp, end = 15.dp),
                value = userPassword,
                onValueChange = {
                    userPassword = it
                },
                shape = RoundedCornerShape(15.dp),
                colors = TextFieldDefaults.outlinedTextFieldColors(
                    containerColor = Color(0xFFFBE4D8),
                    unfocusedBorderColor = Color(0xFFCCCCCC),
                    focusedBorderColor = Color.Black,
                    focusedTextColor = Color.Black
                ),
            )
            Spacer(modifier = Modifier.height(20.dp))
            OutlinedButton(border = BorderStroke(1.dp, Color.Black),
                colors = ButtonDefaults
                .buttonColors(
                    containerColor = Color(0xFFFBE4D8),
                    contentColor = Color(0xFF824D6A)
                ),onClick = {

                }) {
                Text(text = "Login", fontSize = 16.sp)
            }
            Spacer(modifier = Modifier.height(20.dp))
            OutlinedButton(
                colors = ButtonDefaults
                    .buttonColors(
                        containerColor = Color(0xFFFBE4D8),
                        contentColor = Color(0xFF824D6A)
                    ),
                onClick = {

                }) {
                Text(text = "New User Register",fontSize = 16.sp)
            }
            Spacer(modifier = Modifier.height(48.dp))
        }
    }
}