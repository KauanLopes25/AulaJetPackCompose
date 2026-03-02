package com.senai.composelayouts

import android.os.Bundle
import android.text.Layout
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.Size
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.senai.composelayouts.ui.theme.ComposeLayoutsTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ComposeLayoutsTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    //GameOverScreen(modifier = Modifier.padding(innerPadding))
                    PlayGames(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}


@Composable
fun PlayGames(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color.Black),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Column() {
            Row(
                modifier = Modifier
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row() {
                    Text(
                        text = "SCORTE:0050",
                        color = Color.White,
                        fontWeight = FontWeight.Bold
                    )
                }
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        text = "LIVES:",
                        color = Color.White,
                        fontWeight = FontWeight.Bold
                    )
                    AndroidEnemy(color = Color.Green, size = 10.dp)
                    AndroidEnemy(color = Color.Green, size = 10.dp)
                    AndroidEnemy(color = Color.Green, size = 10.dp)
                }
            }
            EnemyLine()
        }
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 40.dp),
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(
                painter = painterResource(R.drawable.outline_360_24),
                contentDescription = "outline 360",
                colorFilter = ColorFilter.tint(Color.White),
                modifier = Modifier.size(100.dp)

            )
            Row(
                modifier = Modifier
                    .background(Color(77, 71, 71, 255))
                    .fillMaxWidth()
            ) {
                Text(
                    modifier = Modifier
                        .padding(vertical = 10.dp)
                        .fillMaxWidth(),
                    textAlign = TextAlign.Center,
                    text = "PRESS START",
                    color = Color.White,
                    fontSize = 25.sp,
                    fontWeight = FontWeight.W600
                )
            }
        }
    }


}

@Composable
fun GameOverScreen(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Color.Black),
        contentAlignment = Alignment.Center
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.Center
        ) {
            AndroidEnemy(color = Color.Red, size = 60.dp)
            AndroidEnemy(color = Color.Green, size = 60.dp)
            AndroidEnemy(color = Color.Blue, size = 60.dp)
            AndroidEnemy(color = Color.Yellow, size = 60.dp)
            AndroidEnemy(color = Color.Green, size = 60.dp)
        }
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center
        ) {
            Text(
                text = "Game Over",
                color = Color.White,
                fontSize = 75.sp,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center,
                fontWeight = FontWeight.W600
            )
        }
    }
}

@Composable
fun AndroidEnemy(modifier: Modifier = Modifier, color: Color, size: Dp) {
    Image(
        painter = painterResource(id = R.drawable.ic_android_black_24dp),
        contentDescription = "Android-icon",
        colorFilter = ColorFilter.tint(color),
        modifier = Modifier.size(size = size)
    )
}

@Composable
fun EnemyLine(modifier: Modifier = Modifier) {
    Row(
        modifier = Modifier
            .fillMaxWidth(),
        horizontalArrangement = Arrangement.Center
    ) {
        AndroidEnemy(color = Color.Red, size = 60.dp)
        AndroidEnemy(color = Color.Green, size = 60.dp)
        AndroidEnemy(color = Color.Blue, size = 60.dp)
        AndroidEnemy(color = Color.Yellow, size = 60.dp)
        AndroidEnemy(color = Color.Green, size = 60.dp)
    }
}