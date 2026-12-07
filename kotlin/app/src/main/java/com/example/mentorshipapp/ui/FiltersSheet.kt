package com.example.mentorshipapp.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

// Article 4, section 6.1: a modal is screen state (an `if`), not a route.
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FiltersSheet(onClose: () -> Unit) {
    ModalBottomSheet(onDismissRequest = onClose) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .navigationBarsPadding()
                .padding(16.dp)
        ) {
            Text("Filters")
            Text("Modal = screen state (Article 4, section 6.1)", Modifier.padding(vertical = 8.dp))
            Button(onClick = onClose) { Text("Close") }
        }
    }
}
