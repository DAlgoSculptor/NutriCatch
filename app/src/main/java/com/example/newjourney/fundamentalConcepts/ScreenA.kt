package com.example.newjourney.fundamentalConcepts

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize

import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import com.example.newjourney.R


//@Composable
//fun AccessStringResource(){
//    Box(modifier = Modifier.fillMaxSize(), contentAlignment =Alignment.Center){
//        Text(text= stringResource(R.string.developer_name) , color = colorResource(R.color.black) , fontWeight = FontWeight.Bold , fontSize = 40.sp)
//    }
//}


@Composable
fun AccessImageResource() {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Image(painter = painterResource(R.drawable.danish), contentDescription = null)
    }
}





