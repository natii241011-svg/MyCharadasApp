package com.nataliagonzalezjimenez.charadas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.fontResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
@Composable
fun StartScreen(onCategorySelected: (String) -> Unit) {
    val luckiestFont = FontFamily(Font(R.font.luckiest_guy))
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "CHARADES",
            style = TextStyle(
                fontSize = 48.sp,
                fontFamily = luckiestFont,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF800000)
            )
        )
        Spacer(modifier = Modifier.height(20.dp))
        Text(
            text = "Select Category",
            style = TextStyle(
                fontSize = 20.sp,
                fontFamily = luckiestFont,
                fontWeight = FontWeight.Normal,
                color = Color.Black
            )
        )
        Spacer(modifier = Modifier.height(40.dp))

        val categories = listOf("Animals", "Movies", "Professions", "Series", "Sports")
        categories.forEach { category ->
            Button(
                onClick = { onCategorySelected(category) },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF800000)),
                modifier = Modifier
                    .fillMaxWidth(0.8f)
                    .padding(vertical = 8.dp)
            ) {
                Text(
                    text = category,
                    color = Color.White,
                    fontSize = 20.sp,
                    fontFamily = luckiestFont,
                    fontWeight = FontWeight.Normal
                )
            }
        }
    }
}
