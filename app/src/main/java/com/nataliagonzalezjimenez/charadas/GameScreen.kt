package com.nataliagonzalezjimenez.charadas

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay

@Composable
fun GameScreen(categoria: String, onGameEnd: (Int) -> Unit) {
    val vinotinto = Color(0xFF800000)
    val luckiestFont = FontFamily(Font(R.font.luckiest_guy))

    val palabrasPorCategoria = mapOf(
        "Animals" to listOf(
            "Dog", "Cat", "Lion", "Tiger", "Elephant",
            "Giraffe", "Horse", "Fish", "Dolphin", "Monkey",
            "Bear", "Wolf", "Fox", "Rabbit", "Kangaroo",
            "Panda", "Snake", "Penguin", "Frog", "Eagle"
        ),
        "Movies" to listOf(
            "Titanic", "Avatar", "Frozen", "Inception", "Joker",
            "Avengers", "The Lion King", "Spiderman", "It", "Encanto",
            "Gladiator", "Harry Potter", "Matrix", "Interstellar", "Frozen II",
            "Toy Story", "Shrek", "Black Panther", "Finding Nemo", "Up"
        ),
        "Series" to listOf(
            "Friends", "Breaking Bad", "Game of Thrones", "Stranger Things", "The Office",
            "Sherlock", "Vikings", "House", "Lost", "Dexter",
            "The Crown", "Narcos", "Money Heist", "The Witcher", "Arrow",
            "The Simpsons", "How I Met Your Mother", "The Mandalorian", "Westworld", "Dark"
        ),
        "Sports" to listOf(
            "Soccer", "Basketball", "Tennis", "Cricket", "Baseball",
            "Hockey", "Golf", "Rugby", "Volleyball", "Boxing",
            "Swimming", "Running", "Cycling", "Skiing", "Gymnastics",
            "Wrestling", "Surfing", "Badminton", "Skating", "Karate"
        ),
        "Professions" to listOf(
            "Doctor", "Teacher", "Engineer", "Chef", "Police",
            "Actor", "Pilot", "Nurse", "Architect", "Soldier",
            "Dentist", "Farmer", "Lawyer", "Scientist", "Mechanic",
            "Journalist", "Artist", "Musician", "Firefighter", "Photographer"
        )
    )

    var palabraActual by remember { mutableStateOf("") }
    var tiempoRestante by remember { mutableStateOf(30) }
    var aciertos by remember { mutableStateOf(0) }

    LaunchedEffect(Unit) {
        palabraActual = palabrasPorCategoria[categoria]?.random() ?: "Without Word"
        while (tiempoRestante > 0) {
            delay(1000L)
            tiempoRestante--
        }
        onGameEnd(aciertos)
    }

    Surface(modifier = Modifier.fillMaxSize(), color = Color.White) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(150.dp)
                    .border(width = 4.dp, color = vinotinto, shape = RoundedCornerShape(16.dp))
                    .background(Color.White, shape = RoundedCornerShape(16.dp)),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = palabraActual,
                    color = Color.Black,
                    fontSize = 36.sp,
                    fontWeight = FontWeight.Normal,
                    fontFamily = luckiestFont
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = "⏱️ $tiempoRestante s",
                color = vinotinto,
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(20.dp))

            Row(
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .height(120.dp)
                        .border(width = 4.dp, color = vinotinto, shape = RoundedCornerShape(16.dp))
                        .background(Color.White, shape = RoundedCornerShape(16.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = "Score" +
                                    "",
                            fontSize = 24.sp,
                            fontFamily = luckiestFont,
                            fontWeight = FontWeight.Bold,
                            color = vinotinto
                        )
                        Text(
                            text = "$aciertos",
                            fontSize = 30.sp,
                            fontFamily = luckiestFont,
                            fontWeight = FontWeight.Normal,
                            color = Color.Black
                        )
                    }
                }

                Spacer(modifier = Modifier.width(16.dp))

                Box(
                    modifier = Modifier
                        .weight(1f)
                        .height(120.dp)
                        .border(width = 4.dp, color = vinotinto, shape = RoundedCornerShape(16.dp))
                        .background(Color.White, shape = RoundedCornerShape(16.dp))
                        .clickable {
                            aciertos++
                            palabraActual = palabrasPorCategoria[categoria]?.random() ?: "No Word"
                        },
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = "Success",
                            fontSize = 24.sp,
                            fontFamily = luckiestFont,
                            fontWeight = FontWeight.Bold,
                            color = vinotinto
                        )
                        Text(
                            text = "✔",
                            fontSize = 24.sp,
                            fontFamily = luckiestFont,
                            fontWeight = FontWeight.Bold,
                            color = Color.Black
                        )
                    }
                }
            }
        }
    }
}
