package com.example.storm.ui.screens.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.storm.ui.theme.StormTheme

@Composable
fun Route(routeName: String, progress: Float, modifier: Modifier = Modifier) {
    Row (
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(text = routeName, fontWeight = FontWeight.Medium)

        Row (
            modifier = Modifier.fillMaxWidth(0.5f)
                .padding(10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            LinearProgressIndicator(
                progress = {progress},
                modifier = Modifier.fillMaxWidth(0.7f)
                    .padding(10.dp)
            )

            Text(
                text = "${(progress * 100).toInt()}%",
                fontWeight = FontWeight.Medium
            )
        }
    }
}

@Preview
@Composable
fun RoutePreview() {
    StormTheme {
        Route(
            routeName = "Home",
            progress = 0.6f
        )
    }
}

@Composable
fun FrequentlyTravelledRoutes(
    modifier: Modifier = Modifier,
    routes: @Composable () -> Unit) {

    Column (
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Text(
            text = "Frequently travelled routes",
            fontSize = 15.sp,
            fontWeight = FontWeight.SemiBold
        )

        Card {
            Column (
                modifier = Modifier.padding(horizontal = 15.dp, vertical = 10.dp)
            ) {
                routes.invoke()
            }
        }
    }
}

@Preview
@Composable
fun FrequentlyTravelledRoutesPreview() {
    StormTheme {
        FrequentlyTravelledRoutes {
            Route(
                routeName = "Home",
                progress = 0.66f,
            )

            Route(
                routeName = "Work",
                progress = 0.47f,
            )

            Route(
                routeName = "31 Dutch St",
                progress = 0.88f,
            )
        }
    }
}