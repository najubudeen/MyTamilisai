package com.example.mytamilisai.ui.theme

import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.Color
import com.example.mytamilisai.ui.screens.responsivescreen.CompactDimens
import com.example.mytamilisai.ui.screens.responsivescreen.Dimens

@Composable
fun AppUtils(
    appDimens: Dimens
    ,content:@Composable () -> Unit
){
    val appDimens = remember {
        appDimens
    }
    CompositionLocalProvider(localAppColor provides AppColor, localMultiSizes provides appDimens) {
        content()
    }
}
val localAppColor = compositionLocalOf {
    ThemeData(
        primaryFirstBg = Color.Unspecified,
        primarySecondBg = Color.Unspecified,
    )
}
val AppColor = ThemeData(
    primaryFirstBg = Color(0xFF854F6C),
    primarySecondBg = Color(0xFF2B124C)
)
val localMultiSizes = compositionLocalOf {
    CompactDimens
}
