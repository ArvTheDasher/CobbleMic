package com.arvthedasher.cobblemic

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.arvthedasher.cobblemic.ui.theme.CobbleMicTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CobbleMicTheme {
                Scaffold( modifier = Modifier.fillMaxSize() ) { innerPadding ->
                    Modifier.padding(innerPadding).Greeting()
                }
            }
        }
    }
}

@Composable
fun Modifier.Greeting() {
    Column(
        modifier = this.padding(24.dp)
    ) {
        Text(text = "🎙 CobbleMic")

        Text(text = "Status: Disconnected")

        Button(onClick = { }) {
            Text("Connect to PC")
        }
    }
}
