package com.example.tbptb.ui.theme

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.BlendMode.Companion.Screen
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.tbptb.viewmodel.MentoringViewModel
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun JadwalMentoringScreen(
    onNavigate: (String) -> Unit,
    viewModel: MentoringViewModel = viewModel()
) {
    Column(modifier = Modifier.padding(16.dp)) {
        TextField(
            value = "",
            onValueChange = {},
            placeholder = { Text("Cari mentor...") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(8.dp))
        LazyColumn {
            items(viewModel.sessions) { session ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(session.nama, style = MaterialTheme.typography.titleMedium)
                        Text(session.pekerjaan)
                        Text("${session.tanggal}, ${session.jam}")
                        Text(session.tempat)
                    }
                }
            }
        }
    }
}