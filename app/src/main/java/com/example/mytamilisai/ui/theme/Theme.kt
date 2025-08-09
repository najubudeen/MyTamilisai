package com.example.mytamilisai.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat
import com.example.mytamilisai.ui.screens.responsivescreen.CompactDimens
import com.example.mytamilisai.ui.screens.responsivescreen.CompactMediumDimens
import com.example.mytamilisai.ui.screens.responsivescreen.CompactSmallDimens
import com.example.mytamilisai.ui.screens.responsivescreen.ExpandedDimens
import com.example.mytamilisai.ui.screens.responsivescreen.RememberWindowInfo
import com.example.mytamilisai.ui.screens.responsivescreen.WindowInfo

private val DarkColorScheme = darkColorScheme(
    primary = Purple80,
    secondary = PurpleGrey80,
    tertiary = Pink80
)
private val LightColorScheme = lightColorScheme(
    primary = Purple40,
    secondary = PurpleGrey40,
    tertiary = Pink40
    /* Other default colors to override
    background = Color(0xFFFFFBFE),
    surface = Color(0xFFFFFBFE),
    onPrimary = Color.White,
    onSecondary = Color.White,
    onTertiary = Color.White,
    onBackground = Color(0xFF1C1B1F),
    onSurface = Color(0xFF1C1B1F),
    */
)

@Composable
fun MyTamilisaiTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color is available on Android 12+
    dynamicColor: Boolean = true,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }

        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = colorScheme.primary.toArgb()
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = darkTheme
        }
    }
    var appDimens = CompactDimens
    //var typo = Compacttypography
    val windowInfo = RememberWindowInfo()

    if (windowInfo.screenWidthInfo is WindowInfo.WindowType.Compact){
        appDimens = CompactSmallDimens
        //typo = CompactSmallTypography
    }else if (windowInfo.screenWidthInfo is WindowInfo.WindowType.Medium){
        appDimens = CompactMediumDimens
        //typo = CompactMediumTypography
    }else{
        appDimens = ExpandedDimens
        //typo = ExpandedTypography
    }


    AppUtils(appDimens = appDimens) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = Typography,
            content = content
        )
    }
}
object AppTheme{
    val color:ThemeData
    @Composable
    get() = localAppColor.current
}
val MaterialTheme.dimens
    @Composable
    get() = localMultiSizes.current