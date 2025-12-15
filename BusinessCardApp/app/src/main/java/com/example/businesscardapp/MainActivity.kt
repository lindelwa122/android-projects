package com.example.businesscardapp

import android.graphics.drawable.Icon
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.rounded.Menu
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SegmentedButtonDefaults.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.businesscardapp.ui.theme.BusinessCardAppTheme
import org.jetbrains.annotations.Contract

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            BusinessCardAppTheme {
                Surface (
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                )
                { ->
                    Column (
                        modifier = Modifier.background(Color(0xaa6bd186)),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center,
                    ) {
                        Profile {
                            Logo()
                            Name(name = "Jennifer Doe")
                            Title(title = "Android Developer Extraordinaire")
                        }

                        ContactsInfo {
                            ContactInfo(info = "+27 73 343 2260", icon = Icons.Filled.Phone)
                            ContactInfo(info = "@AndroidDev", icon = Icons.Filled.Share)
                            ContactInfo(info = "jen.doe@android.com", icon = Icons.Filled.Email)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun Logo(modifier: Modifier = Modifier) {
    val logo: Painter = painterResource(R.drawable.android_logo)

    Image(
        painter = logo,
        contentDescription = "Android Logo",
        modifier = modifier
            .height(100.dp)
    )
}

@Preview(showBackground = true)
@Composable
fun LogoPreview() {
    BusinessCardAppTheme {
        Logo()
    }
}

@Composable
fun Name(name: String, modifier: Modifier = Modifier) {
    Text(
        text = name,
        fontSize = 45.sp,
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun NamePreview() {
    BusinessCardAppTheme {
        Name(name = "Jennifer Doe")
    }
}

@Composable
fun Title(title: String, modifier: Modifier = Modifier) {
    Text(
        text = title,
        color = Color(0xff21853c),
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun TitlePreview() {
    BusinessCardAppTheme {
        Title(title = "Android Developer Extraordinaire")
    }
}

@Composable
fun Profile(modifier: Modifier = Modifier, content: @Composable (() -> Unit)) {
    Column (
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally)
    {
        content.invoke()
    }
}

@Preview(showBackground = true)
@Composable
fun ProfilePreview() {
    BusinessCardAppTheme {
        Profile {
            Logo()
            Name(name = "Jennifer Doe")
            Title(title = "Android Developer Extraordinaire")
        }
    }
}

@Composable
fun ContactInfo(info: String, icon: ImageVector, modifier: Modifier = Modifier) {
    Row (horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        Icon(
            imageVector = icon,
            contentDescription = "Localized description",
            tint = Color(0xff21853c)
        )

        Text(
            text = info,
            modifier = modifier
        )
    }
}

@Preview(showBackground = true)
@Composable
fun ContactInfoPreview() {
    BusinessCardAppTheme {
        ContactInfo(info = "+27 73 343 2260", icon = Icons.Filled.Phone)
    }
}

@Composable
fun ContactsInfo(modifier: Modifier = Modifier, content: @Composable () -> Unit) {
    Column (
        verticalArrangement = Arrangement.spacedBy(8.dp),
        modifier = modifier
    ) {
        content.invoke()
    }
}

@Preview(showBackground = true)
@Composable
fun ContactsInfoPreview() {
    BusinessCardAppTheme {
        ContactsInfo {
            ContactInfo(info = "+27 73 343 2260", icon = Icons.Filled.Phone)
            ContactInfo(info = "@AndroidDev", icon = Icons.Filled.Share)
            ContactInfo(info = "jen.doe@android.com", icon = Icons.Filled.Email)
        }
    }
}






