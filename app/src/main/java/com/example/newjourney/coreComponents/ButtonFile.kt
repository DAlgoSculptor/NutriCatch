package com.example.newjourney.coreComponents

import android.widget.Toast
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
//import kotlin.coroutines.jvm.internal.CompletedContinuation.context

// Filled Button


@Composable

fun FilleButtonSample() {
    val context = LocalContext.current
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Button(onClick = { Toast.makeText(context, " Hey Danish Bhai Button Clicked Ho gayil baa Ja Abb So ", Toast.LENGTH_SHORT).show() }) {
            Text("Submit")

        }
    }

}




@Composable
fun TonalButtonSample(){
    val context = LocalContext.current
    Box(modifier = Modifier.fillMaxSize() , contentAlignment = Alignment.Center){
        FilledTonalButton(onClick = {Toast.makeText(context , "Tonal Button clicked" , Toast.LENGTH_SHORT).show()}){
            Text("Submit")
        }
    }
}




@Composable
fun  OutLineButtonSample(){
    val context = LocalContext.current
    Box(modifier = Modifier.fillMaxSize() , contentAlignment = Alignment.Center){
        OutlinedButton(onClick = { Toast.makeText(context , "OutLine Button Clicked" , Toast.LENGTH_SHORT).show()}) {
            Text("Outlined Button")
        }
    }
}


@Composable
fun ElevatedButtonSample(){
    val context = LocalContext.current
    Box(modifier = Modifier.fillMaxSize() , contentAlignment = Alignment.Center){
        ElevatedButton(onClick = {Toast.makeText(context , "Elevated Button Clicked" , Toast.LENGTH_SHORT).show()}){
            Text("Elevated Button")

        }
    }
}



@Composable

fun TextButtonSample(){
    val context = LocalContext.current
    Box(modifier = Modifier.fillMaxSize() , contentAlignment = Alignment.Center){
        TextButton(onClick = {Toast.makeText(context , "Text Button Clicked" , Toast.LENGTH_SHORT).show()}) {
            Text("Text Button")
        }

    }
}