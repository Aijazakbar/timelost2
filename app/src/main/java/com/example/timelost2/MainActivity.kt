// MainActivity.kt
package com.example.timelost2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.timelost2.ui.theme.TimeLost2Theme
import java.time.LocalTime

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            TimeLost2Theme {
                Box(modifier = Modifier.fillMaxSize()) {
                    // Countdown in the center
                    CountdownTimer(modifier = Modifier.align(Alignment.Center))

                    // "@aaju" in the bottom-right corner
                    Text(
                        text = "@aaju",
                        fontSize = 14.sp,
                        color = Color.Gray,
                        modifier = Modifier
                            .align(Alignment.BottomEnd)
                            .padding(16.dp)
                    )
                }
            }
        }
    }
}

@Composable
fun CountdownTimer(modifier: Modifier = Modifier) {
    val currentTime = remember { mutableStateOf(LocalTime.now()) }

    // Update time every second
    LaunchedEffect(Unit) {
        while (true) {
            currentTime.value = LocalTime.now()
            kotlinx.coroutines.delay(1000)
        }
    }

    val remainingTime = remember(currentTime.value) {
        val now = currentTime.value
        val endOfDay = LocalTime.MIDNIGHT
        val secondsRemaining = 24 * 3600 - now.toSecondOfDay()
        val hours = secondsRemaining / 3600
        val minutes = (secondsRemaining % 3600) / 60
        val seconds = secondsRemaining % 60
        String.format("%02d:%02d:%02d", hours, minutes, seconds)
    }

    Text(
        text = remainingTime,
        style = MaterialTheme.typography.headlineLarge.copy(
            fontWeight = FontWeight.Bold,
            fontSize = 48.sp
        ),
        modifier = modifier
    )
}
