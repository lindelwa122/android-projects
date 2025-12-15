package com.example.composearticle

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ModifierLocalBeyondBoundsLayout
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.Paragraph
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.composearticle.ui.theme.ComposeArticleTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ComposeArticleTheme {
                Surface (
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background) { ->
                    Column {
                        ImageHeader()
                        Header(
                            text = stringResource(R.string.title),
                            modifier = Modifier
                                .padding(16.dp)
                        )
                        ParagraphOne(
                            text = stringResource(R.string.paragraph1),
                            modifier = Modifier
                                .padding(start = 16.dp, end = 16.dp)
                        )
                        ParagraphTwo(
                            text = stringResource(R.string.paragraph2),
                            modifier = Modifier
                                .padding(16.dp)
                        )
                    }

            }
        }
        }
    }
}

@Composable
fun ImageHeader(modifier: Modifier = Modifier ) {
    val image: Painter = painterResource(R.drawable.bg_compose_background)

    Image(
        painter = image,
        contentDescription = null
    )
}

@Preview(showBackground = true)
@Composable
fun ImageHolderPreview() {
    ComposeArticleTheme {
        ImageHeader()
    }
}

@Composable
fun ParagraphOne(text: String, modifier: Modifier = Modifier) {
    Text(
        text = text,
        textAlign = TextAlign.Justify,
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun ParagraphOnePreview() {
    ComposeArticleTheme {
        ParagraphOne(text = stringResource(R.string.paragraph1))
    }
}

@Composable
fun ParagraphTwo(text: String, modifier: Modifier = Modifier) {
    Text(
        text = text,
        textAlign = TextAlign.Justify,
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun ParagraphTwoPreview() {
    ComposeArticleTheme {
        ParagraphTwo(text = stringResource(R.string.paragraph2))
    }
}

@Composable
fun Header(text: String, modifier: Modifier = Modifier) {
    Text(
        text = text,
        fontSize = 24.sp,
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun HeaderPreview() {
    ComposeArticleTheme {
        Header(text = stringResource(R.string.title))
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ComposeArticleTheme {
        Greeting("Android")
    }
}


@Composable
fun List(modifier: Modifier = Modifier, content: @Composable () -> Unit) {
    Column {
        content.invoke()
    }
}

@Preview
@Composable
fun ListPreview() {
    ComposeArticleTheme {
        List(modifier = Modifier) {
            Text(text = "Hi, I'm Bill")
        }
    }
}
