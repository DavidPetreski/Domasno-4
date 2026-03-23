package com.example.recnikcompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    RecnikApp()
                }
            }
        }
    }
}

@Composable
fun RecnikApp() {
    var zbor by remember { mutableStateOf("") }
    var prevod by remember { mutableStateOf("") }
    val lista = remember { mutableStateListOf<Pair<String, String>>() }

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Мојот Речник (Compose)", style = MaterialTheme.typography.headlineMedium)

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = zbor,
            onValueChange = { zbor = it },
            label = { Text("Збор (EN)") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = prevod,
            onValueChange = { prevod = it },
            label = { Text("Превод (MK)") },
            modifier = Modifier.fillMaxWidth().padding(top = 8.dp)
        )

        Button(
            onClick = {
                if (zbor.isNotBlank() && prevod.isNotBlank()) {
                    lista.add(0, zbor to prevod)
                    zbor = ""; prevod = ""
                }
            },
            modifier = Modifier.fillMaxWidth().padding(top = 16.dp)
        ) {
            Text("Додади во листата")
        }

        Spacer(modifier = Modifier.height(20.dp))

        LazyColumn(modifier = Modifier.fillMaxSize()) {
            items(lista) { stavka ->
                Card(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
                    Text("${stavka.first} - ${stavka.second}", modifier = Modifier.padding(16.dp))
                }
            }
        }
    }
}