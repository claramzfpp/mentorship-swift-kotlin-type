package com.example.mentorshipapp.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.mentorshipapp.presentation.ProfileViewModel

// Article 3, section 5.2: the detail screen receives only the route's id and loads the profile itself.
@Composable
fun ProfileScreen(id: String, viewModel: ProfileViewModel, onBack: () -> Unit) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(id) { viewModel.load(id) }

    Scaffold(
        topBar = { AppTopBar(title = "Profile", onBack = onBack) },
        contentWindowInsets = androidx.compose.foundation.layout.WindowInsets(0)
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            if (state.isLoading) {
                CircularProgressIndicator(Modifier.align(Alignment.Center))
            }
            state.error?.let { Text(it, Modifier.align(Alignment.TopStart).padding(16.dp)) }
            state.profile?.let { ProfileCard(it, Modifier.padding(16.dp)) }
        }
    }
}
