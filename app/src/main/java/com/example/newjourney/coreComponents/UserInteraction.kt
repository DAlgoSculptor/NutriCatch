package com.example.newjourney.coreComponents

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.text.ClickableText
import androidx.compose.foundation.text.selection.DisableSelection
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.sp


@Composable

fun PartiallySelectableText(){

    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center){
        Column {
            Text("This is selectable one")
            Text("This one too")
            Text("This one too")
            Text("This one too")

            DisableSelection {
                Text("This is not selectable")
                Text("This one too")
            }

        }


    }

}



@Composable
fun AnnotatedStringWithListenerSample() {
    val uriHandler = LocalUriHandler.current

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        val annotatedText = buildAnnotatedString {
            append("Visit website to our Portfolio")

            // Add link annotation
            pushStringAnnotation(
                tag = "URL",
                annotation = "https://danish-port.vercel.app/"
            )

            withStyle(
                style = SpanStyle(
                    color = Color.Blue,
                    fontSize = 18.sp
                )
            ) {
                append(" Android Developer")
            }

            pop() // end annotation
        }

        // Clickable Text
        ClickableText(
            text = annotatedText,
            onClick = { offset ->
                annotatedText.getStringAnnotations(tag = "URL", start = offset, end = offset)
                    .firstOrNull()?.let { annotation ->
                        uriHandler.openUri(annotation.item) // open link
                    }
            }
        )
    }
}
