package com.nataliagonzalezjimenez.charadas

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun EndScreen(puntaje: Int, onRestart: () -> Unit) {
    val vinotinto = Color(0xFF800000)
    val luckiestFont = FontFamily(Font(R.font.luckiest_guy))

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Time's Out!",
            fontSize = 36.sp,
            fontFamily = luckiestFont,
            fontWeight = FontWeight.Bold,
            color = vinotinto
        )

        Spacer(modifier = Modifier.height(30.dp))

        Box(
            modifier = Modifier
                .fillMaxWidth(0.6f)
                .height(100.dp)
                .border(width = 4.dp, color = vinotinto, shape = RoundedCornerShape(16.dp))
                .background(Color.White, shape = RoundedCornerShape(16.dp)),
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = "Score",
                    fontSize = 24.sp,
                    fontFamily = luckiestFont,
                    fontWeight = FontWeight.Bold,
                    color = vinotinto
                )
                Text(
                    text = "$puntaje",
                    fontSize = 32.sp,
                    fontFamily = luckiestFont,
                    fontWeight = FontWeight.Normal,
                    color = Color.Black
                )
            }
        }

        Spacer(modifier = Modifier.height(40.dp))

        Button(
            onClick = onRestart,
            colors = ButtonDefaults.buttonColors(containerColor = vinotinto),
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier
                .fillMaxWidth(0.6f)
                .height(55.dp)
        ) {
            Text(
                text = "Play Again",
                fontSize = 20.sp,
                fontFamily = luckiestFont,
                fontWeight = FontWeight.Normal,
                color = Color.White
            )
        }
    }
}
