package com.example.newjourney.coreComponents

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.basicMarquee
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.sp

import androidx.compose.ui.text.style.TextOverflow


@Composable

fun SimpleText() {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Text(
            "Hello Danish Nawaz",
            color = Color.Green,
            fontSize = 36.sp,
            fontWeight = FontWeight.SemiBold,
            fontStyle = FontStyle.Italic,
            style = TextStyle(
                shadow = Shadow(color = Color.Green, blurRadius = 20f)
            )
        )
    }
}


@Composable
fun ColorFullText() {
    val randomColor = listOf(
        Color.Blue,
        Color.Red,
        Color.Green,
        Color.Yellow,
        Color.Magenta,
        Color.Cyan,
        Color.DarkGray,
        Color.LightGray

    )

    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Text(
            text = buildAnnotatedString {
                append("Don't vex me!!!\n")
                withStyle(
                    SpanStyle(
                        brush = Brush.linearGradient(
                            colors = randomColor
                        )

                    )
                ) {
                    append("cuz I'm a machine\n")

                }
                append("tell them to call me a machine")
            }
        )
    }


}


@OptIn(ExperimentalFoundationApi::class)
@Composable
fun ScrollAbleText() {         // Marquee Text
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Text(
            "In today’s fast-paced digital world, technology".repeat(
                50
            ),
            maxLines = 2,
            modifier = Modifier.basicMarquee(),
            fontSize = 50.sp,
            overflow = TextOverflow.Ellipsis
        )

    }

}

