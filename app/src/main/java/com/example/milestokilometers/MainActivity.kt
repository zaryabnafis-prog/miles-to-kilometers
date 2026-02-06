package com.example.milestokilometers

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MilesToKilometers()
        }
    }
}

@Composable
fun MilesToKilometers() {
    var milesText by remember { mutableStateOf("") }

    val miles = milesText.toDoubleOrNull() ?: 0.0
    val kilometers = miles * 1.609

    Column(modifier = Modifier.padding(16.dp)) {

        Text(text = "Miles to kilometers")

        OutlinedTextField(
            value = milesText,
            onValueChange = { milesText = it },
            label = { Text("Miles") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(text = "Kilometers: $kilometers")
    }
}
