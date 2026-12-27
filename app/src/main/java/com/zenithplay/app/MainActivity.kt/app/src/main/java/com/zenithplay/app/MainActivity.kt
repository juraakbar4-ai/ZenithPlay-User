package com.zenithplay.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ZenithPlayApp()
        }
    }
}

@Composable
fun ZenithPlayApp() {
    val background = Color(0xFF101018)
    val purple = Color(0xFF8B5CF6)

    MaterialTheme {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(background)
                .padding(20.dp)
        ) {
            Text(
                text = "ZENITHPLAY",
                color = purple,
                fontSize = 28.sp
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Your Entertainment Universe",
                color = Color.White,
                fontSize = 14.sp
            )

            Spacer(modifier = Modifier.height(30.dp))

            Text(
                text = "Selamat Datang!",
                color = Color.White,
                fontSize = 24.sp
            )

            Spacer(modifier = Modifier.height(20.dp))

            Button(
                onClick = {},
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = purple
                ),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text("MULAI MENONTON")
            }

            Spacer(modifier = Modifier.height(25.dp))

            Text(
                text = "Kategori Film",
                color = Color.White,
                fontSize = 20.sp
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = "Film   |   Series   |   Anime",
                color = Color.LightGray,
                fontSize = 16.sp
            )

            Spacer(modifier = Modifier.height(30.dp))

            Text(
                text = "ZEN COINS",
                color = purple,
                fontSize = 20.sp
            )

            Text(
                text = "0 Coins",
                color = Color.White,
                fontSize = 24.sp
            )
        }
    }
}
