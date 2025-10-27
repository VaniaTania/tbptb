package com.example.tbptb.ui.theme.mentoring

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun CatatanMentoringScreen() {
    var catatan by remember { mutableStateOf("") }

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Catatan Mentoring", style = MaterialTheme.typography.headlineSmall)
        Spacer(Modifier.height(8.dp))
        TextField(
            value = catatan,
            onValueChange = { catatan = it },
            placeholder = { Text("Tulis catatan di sini...") },
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp)
        )
        Spacer(Modifier.height(16.dp))
        Row(horizontalArrangement = Arrangement.SpaceEvenly, modifier = Modifier.fillMaxWidth()) {
            Icon(Icons.Default.List, contentDescription = "List")
            Icon(Icons.Default.AttachFile, contentDescription = "Lampiran")
            Icon(Icons.Default.Edit, contentDescription = "Edit")
            Icon(Icons.Default.Image, contentDescription = "Gambar")
        }
    }
}