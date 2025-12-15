package com.example.storm.ui.screens.home

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.storm.ui.theme.StormTheme

@Composable
fun Alert(alertTitle: String, alertMessage: String, modifier: Modifier = Modifier) {
    Text(text = buildAnnotatedString {
        withStyle(style = SpanStyle(fontWeight = FontWeight.Bold)) {
            append(alertTitle)
        }
        append(": $alertMessage")
    })
}

@Preview
@Composable
fun AlertPreview() {
    StormTheme {
        Alert(
            alertTitle = "Hazardous Alert",
            alertMessage = "Snow and thunderstorm with heavy rain reported at 122 Main Road. " +
                    "Driving conditions may be extremely dangerous."
        )
    }
}

@Composable
fun RecentAlerts(
    modifier: Modifier = Modifier,
    alerts: @Composable () -> Unit
    ) {

    Column (modifier = modifier) {
        Text(
            text = "Recent Alerts",
            fontSize = 15.sp,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.padding(bottom = 10.dp)
        )

        Card (modifier = modifier) {
            Column (
                modifier = Modifier.padding(horizontal = 15.dp, vertical = 10.dp)
            ) {
                alerts.invoke()
            }
        }
    }
}

@Preview
@Composable
fun RecentAlertsPreview() {
    StormTheme {
        RecentAlerts {
            Alert(
                alertTitle = "Hazardous Alert",
                alertMessage = "Snow and thunderstorm with heavy rain reported at 122 Main Road. " +
                        "Driving conditions may be extremely dangerous."
            )

            Spacer(modifier = Modifier.padding(bottom = 10.dp))

            HorizontalDivider()

            Spacer(modifier = Modifier.padding(bottom = 5.dp))

            Alert(
                alertTitle = "Hazardous Alert",
                alertMessage = "Snow and thunderstorm with heavy rain reported at 122 Main Road. " +
                        "Driving conditions may be extremely dangerous."
            )

            Spacer(modifier = Modifier.padding(bottom = 10.dp))

            HorizontalDivider()

            Spacer(modifier = Modifier.padding(bottom = 5.dp))

            Alert(
                alertTitle = "Hazardous Alert",
                alertMessage = "Snow and thunderstorm with heavy rain reported at 122 Main Road. " +
                        "Driving conditions may be extremely dangerous."
            )
        }
    }
}