package com.example.lemonade

import android.os.Bundle
import androidx.compose.material3.Button
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lemonade.ui.theme.LemonadeTheme
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LemonadeTheme {
                Surface() {
                    LemonadeApp()
                }

                }
            }
        }
    }

@Composable
fun LemonadeTopBar(modifier: Modifier = Modifier) {
    Surface(color = Color.Yellow){
        Row(
            horizontalArrangement = Arrangement.Center,
            modifier = modifier.fillMaxWidth().statusBarsPadding()
        ) {
            Text(
                text = "Lemonade",
                Modifier.padding(16.dp),
                fontSize = 25.sp

            )
        }
    }
}

@Composable
fun LemonadeImageButton(modifier: Modifier= Modifier){

    var result by remember { mutableStateOf(1) }
    var squeezeCount by remember { mutableStateOf(0) }

    val imageResource  = when(result){
        1 -> R.drawable.lemon_tree
        2 -> R.drawable.lemon_squeeze
        3 -> R.drawable.lemon_drink
        4 -> R.drawable.lemon_restart
        else -> R.drawable.lemon_tree
        }

    val textResource = when (result) {
        1 -> R.string.Lemon_Tree
        2 -> R.string.Lemon
        3 -> R.string.Glass_of_lemonade
        4 -> R.string.Empty_glass
        else -> R.string.Lemon_Tree
    }
    Column( verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier.fillMaxSize()
    ) {
        Button(
            onClick = {
                when (result) {
                    1 -> {
                        result = 2
                        squeezeCount = (2..4).random()
                    }
                    2 -> {
                        squeezeCount--
                        if (squeezeCount == 0) {
                            result = 3
                        }
                    }
                    3 -> result = 4

                    4 -> result = 1
                }
            }
        ) {

            Image(
                painter = painterResource(imageResource),
                contentDescription = null
            )
        }
            Text(
                text = stringResource(textResource),
           )
        }
    }

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun LemonadeApp() {
    LemonadeTheme {
        Column(
        ) {
            LemonadeTopBar()
            LemonadeImageButton(
                modifier = Modifier
                    .fillMaxSize()
                    .wrapContentSize(Alignment.Center)

            )
        }
    }
}