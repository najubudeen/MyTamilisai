package com.example.mytamilisai.ui.screens.responsivescreen

import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

data class Dimens(
    val bg_block_width:Float = 0f,
    val spacer_img:Dp = 0.dp,
    val textfield:Float = 0f,
    val extra_large:TextUnit = 0.sp
)
val CompactSmallDimens = Dimens(
    bg_block_width = 0.8f,
    spacer_img = 20.dp,
    textfield = 0.8f,
    extra_large = 32.sp

)
val CompactMediumDimens = Dimens(
    bg_block_width = 0.8f,
    spacer_img = 20.dp,
    textfield = 0.7f,
    extra_large = 36.sp
)

val CompactDimens = Dimens(
    bg_block_width = 1f,
    spacer_img = 10.dp,
    textfield = 0.7f
)
val MediumDimens = Dimens(
    bg_block_width = 1f,
    spacer_img = 10.dp,
    textfield = 0.7f
)
val ExpandedDimens = Dimens(
    bg_block_width = 0.6f,
    spacer_img = 10.dp,
    textfield = 0.3f,
    extra_large = 42.sp
)
