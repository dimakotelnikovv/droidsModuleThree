package com.example.droid2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.droid2.ui.theme.AppTheme
import com.example.droid2.ui.theme.Montserrat

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Column (
        modifier = Modifier.fillMaxSize()
    ) {
        TheCard(name)
        TheCard(name)
    }

}

@Composable
fun TheCard(name: String) {
    Card (
        modifier = Modifier.fillMaxWidth().padding(vertical = 40.dp, horizontal = 40.dp)
            .height(150.dp)
    ) {
        Row {
            Image(
                painter = painterResource(R.drawable.ic_launcher_foreground),
                contentDescription = "hm",
                modifier = Modifier.size(100.dp)
                    .align(Alignment.CenterVertically),
                contentScale = ContentScale.Crop
            )
            Column {
                Text(
                    style = MaterialTheme.typography.titleLarge,
                    text = "Hello $name!",
                    //fontFamily = Montserrat
                )
                Text(
                    text = "Hello $name!",
                    //fontFamily = Montserrat
                )
            }
        }
    }
}