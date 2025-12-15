package com.example.droid6

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.windowsizeclass.calculateWindowSizeClass
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.droid6.ui.theme.Droid6Theme
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.windowsizeclass.ExperimentalMaterial3WindowSizeClassApi
import androidx.compose.ui.unit.dp
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass

class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3WindowSizeClassApi::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Droid6Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    val windowSizeClass = calculateWindowSizeClass(activity = this)
                    AdaptiveLayout(windowSizeClass.widthSizeClass)
                }
            }
        }
    }
}

@Composable
fun AdaptiveLayout(
    windowSize: WindowWidthSizeClass,
    modifier: Modifier = Modifier
) {
    when (windowSize) {
        WindowWidthSizeClass.Compact -> {
            SingleColumnLayout(modifier)
        }
        WindowWidthSizeClass.Medium -> {
            TwoColumnLayout(modifier)
        }
        WindowWidthSizeClass.Expanded -> {
            TwoColumnLayout(modifier)
        }
        else -> {
            SingleColumnLayout(modifier)
        }
    }
}

@Composable
fun SingleColumnLayout(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text("Компактный макет", style = MaterialTheme.typography.headlineSmall)
        Spacer(modifier = Modifier.padding(8.dp))
        LazyColumn {
            items(10) { index ->
                Card(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(vertical = 4.dp)
                ) {
                    Text(
                        text = "Элемент $index",
                        modifier = Modifier.padding(16.dp)
                    )
                }
            }
        }
    }
}

@Composable
fun TwoColumnLayout(modifier: Modifier = Modifier) {
    Row(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Column(
            modifier = Modifier.weight(1f)
        ) {
            Text("Список элементов", style = MaterialTheme.typography.headlineSmall)
            Spacer(modifier = Modifier.padding(8.dp))

            LazyColumn(
                modifier = Modifier.weight(1f)
            ) {
                items(10) { index ->
                    Card(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(vertical = 4.dp)
                    ) {
                        Text(
                            text = "Элемент $index",
                            modifier = Modifier.padding(16.dp)
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.padding(16.dp))
        Column(
            modifier = Modifier.weight(1f)
        ) {
            Text("Детали", style = MaterialTheme.typography.headlineSmall)
            Spacer(modifier = Modifier.padding(8.dp))

            Card(
                modifier = Modifier.fillMaxSize()
            ) {
                Column(
                    modifier = Modifier.padding(16.dp)
                ) {
                    Text("Выберите элемент из списка", style = MaterialTheme.typography.bodyLarge)
                    Text("Здесь будет отображаться подробная информация о выбранном элементе")

                    Spacer(modifier = Modifier.padding(16.dp))

                    Button(onClick = {}) {
                        Text("Действие")
                    }
                }
            }
        }
    }
}