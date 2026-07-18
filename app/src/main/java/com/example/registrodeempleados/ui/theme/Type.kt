package com.example.registrodeempleados.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.registrodeempleados.R

val AbrilFatfaceFont = FontFamily(
    Font(resId = R.font.abrilfatface_regular, weight = FontWeight.Normal)
)

val CustomTypography = Typography(
    displayLarge = TextStyle(
        fontFamily = AbrilFatfaceFont,
        fontWeight = FontWeight.Normal,
        fontSize = 57.sp
    ),
    titleLarge = TextStyle(
        fontFamily = AbrilFatfaceFont,
        fontWeight = FontWeight.Normal,
        fontSize = 22.sp
    ),
    bodyLarge = TextStyle(
        fontFamily = AbrilFatfaceFont,
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp
    ),
    bodyMedium = TextStyle(
        fontFamily = AbrilFatfaceFont,
        fontWeight = FontWeight.Normal,
        fontSize = 14.sp
    ),
    labelSmall = TextStyle(
        fontFamily = AbrilFatfaceFont,
        fontWeight = FontWeight.Normal,
        fontSize = 11.sp
    )
)
