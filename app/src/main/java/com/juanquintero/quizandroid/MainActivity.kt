package com.juanquintero.quizandroid

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.juanquintero.quizandroid.ui.theme.JuanQuinteroQuizAndroidTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            JuanQuinteroQuizAndroidTheme {
                    pantalla_inicio()

                }
            }
        }
    }
}

@Composable
fun pantalla_inicio(){
    Column() {
        Text(
            text = "Encabezado", modifier = Modifier.padding(start = 26.dp, end = 26.dp))



    }

    Row() {
        Text(
            text = "Item 1",
            fontSize= 30.sp,
        )
        Text(
            text = "Item 2",
            fontSize = 30.sp
        )
        Text(
            text = "Item 3",
            fontSize = 30.sp
        )
    }
}

