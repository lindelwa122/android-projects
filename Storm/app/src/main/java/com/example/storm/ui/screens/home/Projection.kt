package com.example.storm.ui.screens.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.storm.ui.theme.StormTheme

@Composable
fun Projection(
    icon: ImageVector,
    weatherStatus: String,
    temperature: Int,
    safetyStatus: String,
    safetyColor: Color,
    modifier: Modifier = Modifier
) {
    Card (modifier = modifier) {
        Column(
            modifier = Modifier.padding(horizontal = 15.dp, vertical = 20.dp)
                .fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Text(text = "Weather data for the next 3 hours")

            Row (
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column (
                    modifier = Modifier.fillMaxWidth(0.5f),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(
                        imageVector = icon,
                        contentDescription=weatherStatus,
                        modifier= Modifier.size(62.dp)
                    )
                    Text(text = weatherStatus, textAlign = TextAlign.Center)
                }

                Column (
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    val degreeSymbol = "\u00B0"
                    Text(
                        text = "$temperature$degreeSymbol F",
                        fontWeight = FontWeight.Bold,
                        fontSize = 32.sp
                    )
                }
            }

            Text(
                text = safetyStatus,
                color = safetyColor,
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}

@Preview
@Composable
fun ProjectionPreview() {
    StormTheme {
        Projection(
            icon = Icons.Rounded.Person,
            weatherStatus = "Cloudy",
            safetyStatus = "You're safe",
            temperature = 23,
            safetyColor = Color(0, 128, 0),
            modifier = Modifier.fillMaxWidth()
                .padding(horizontal = 15.dp, vertical = 20.dp)
                .statusBarsPadding()
        )
    }
}