package com.example.coffeeshop.presentation.splash_screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.coffeeshop.R

@Composable
fun SplashScreen() {

    Box(
        modifier = Modifier
            .fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {

        Image(
            painter = painterResource(id = R.drawable.splash_pic),
            contentDescription = "Splash Screen",
            contentScale = ContentScale.Fit
        )
        ElevatedButton(
            onClick = {},
            shape = RoundedCornerShape(8.dp),
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(horizontal = 28.dp, vertical = 32.dp)
                .fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = colorResource(id = R.color.pumpkin_orange),
                contentColor = Color.White
            )

        ) {
            Text(
                text = "Get Started",
                modifier = Modifier.padding(4.dp),
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp,
                color = colorResource(id = R.color.darkBrown)

            )
        }
        CoffeeShopHeader(
                modifier = Modifier
                    .padding(top = 60.dp, end = 40.dp)
                    .align(Alignment.TopEnd)
        )

    }

}

@Composable
private fun CoffeeShopHeader(
    modifier: Modifier = Modifier
){
    Text(
        text = buildAnnotatedString {
            withStyle(SpanStyle(
                color = Color.White

            )){
                append("Coffe\n")
            }
            withStyle(
                SpanStyle(
                    color = colorResource(id = R.color.pumpkin_orange)
                )
            ){
                append("H")
            }
            withStyle(SpanStyle(
                color = Color.White
            )){
                append("ouse")
            }

        },

        fontFamily = FontFamily.Cursive,
        modifier = modifier,
        fontWeight = FontWeight.ExtraBold,
        fontSize = 92.sp,
        lineHeight = 90.sp,
        letterSpacing = 2.sp,
        fontStyle = FontStyle.Italic
    )
}