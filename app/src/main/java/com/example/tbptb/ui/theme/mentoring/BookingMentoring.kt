package com.example.tbptb.ui.theme.mentoring

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.tbptb.model.MentoringSession
import com.example.tbptb.viewmodel.MentoringViewModel

@Composable
fun BookingMentoringScreen(viewModel: MentoringViewModel = viewModel()) {
    var nama by remember { mutableStateOf("") }
    var pekerjaan by remember { mutableStateOf("") }
    var tanggal by remember { mutableStateOf("") }
    var jam by remember { mutableStateOf("") }
    var tempat by remember { mutableStateOf("") }

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Booking Mentoring", style = MaterialTheme.typography.headlineSmall)
        Spacer(Modifier.height(8.dp))

        OutlinedTextField(value = nama, onValueChange = { nama = it }, label = { Text("Nama Lengkap") })
        OutlinedTextField(value = pekerjaan, onValueChange = { pekerjaan = it }, label = { Text("Pekerjaan") })
        OutlinedTextField(value = tanggal, onValueChange = { tanggal = it }, label = { Text("Tanggal") })
        OutlinedTextField(value = jam, onValueChange = { jam = it }, label = { Text("Jam") })
        OutlinedTextField(value = tempat, onValueChange = { tempat = it }, label = { Text("Tempat") })

        Spacer(Modifier.height(16.dp))
        Button(
            onClick = {
                val newSession = MentoringSession(nama, pekerjaan, tanggal, jam, tempat)
                viewModel.addSession(newSession)
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Book Now")
        }
    }
}