package com.example.composearticle

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.composearticle.ui.theme.ComposeArticleTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ComposeArticleTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                )
                {
                    ComposeArticleImage(
                        title = stringResource(R.string.title_jetpack_compose_tutorial),
                        shortcompose = stringResource(R.string.compose_short_desc),
                        longcompose = stringResource(R.string.compose_long_desc),
                        modifier = Modifier.padding(8.dp)
                    )
                }
            }
        }
    }
}

@Composable
fun ComposeArticleImage(title: String,shortcompose:String,longcompose: String,modifier : Modifier = Modifier){
    val image = painterResource(R.drawable.bg_compose_background)

    Column() {
        Image(
            painter = image,
            contentDescription = null,
            contentScale = ContentScale.FillWidth,
            modifier = Modifier
                .padding(top = 42.dp)

            )
        ComposeArticle(
            title = title,
            shortcompose = shortcompose,
            longcompose = longcompose,
            modifier = Modifier
                .padding(38.dp)
        )
    }

}

@Composable
fun ComposeArticle(title: String,shortcompose:String,longcompose: String,modifier : Modifier =Modifier)
{
    Column(verticalArrangement = Arrangement.Center, modifier = Modifier)
    {
        Text(
            text = title,
            fontSize = 24.sp,
            lineHeight = 10.sp,
            modifier = Modifier.padding(8.dp)
        )
        Text(
            text = shortcompose,
            fontSize = 12.sp,
            modifier = Modifier
                .padding(8.dp)
                .align(alignment = Alignment.CenterHorizontally)
            )
        Text(
            text = longcompose,
            fontSize = 12.sp,
            modifier = Modifier
                .padding(8.dp)
                .align(alignment = Alignment.CenterHorizontally)
            
        )
    }

}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun GreetingPreview() {
    ComposeArticleTheme {
        ComposeArticleImage(
            title = stringResource(R.string.title_jetpack_compose_tutorial),
            shortcompose = stringResource(R.string.compose_short_desc),
            longcompose =  stringResource(R.string.compose_long_desc)
        )
    }
}