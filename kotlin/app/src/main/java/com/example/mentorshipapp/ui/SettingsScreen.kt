package com.example.mentorshipapp.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.mentorshipapp.lessons.Counter
import com.example.mentorshipapp.lessons.Greeting
import com.example.mentorshipapp.lessons.User

// "Settings" tab (Article 4) + showcase of the small examples from Articles 1 and 2
@Composable
fun SettingsScreen() {
    Scaffold(
        topBar = { AppTopBar(title = "Settings") },
        contentWindowInsets = WindowInsets(0)
    ) { innerPadding ->
        Column(Modifier.verticalScroll(rememberScrollState()).padding(innerPadding)) {
            Screen {
                Column(verticalArrangement = Arrangement.spacedBy(24.dp)) {
                    Section("Greeting") { Greeting() }
                    Section("Counter with remember") { Counter() }
                    Section("Badge with parameters") {
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Badge(label = "new", color = BadgeGreen)
                            Badge(label = "error", color = BadgeRed)
                        }
                    }
                    Section("Modifier order: background before padding vs padding before background") {
                        Row(horizontalArrangement = Arrangement.spacedBy(24.dp)) {
                            // Background first: covers only the text.
                            Text("A", Modifier.background(Color.Blue).padding(16.dp), color = Color.White)
                            // Padding first: the background covers text + padding.
                            Text("A", Modifier.padding(16.dp).background(Color.Blue), color = Color.White)
                        }
                    }
                    Section("Label on the left, value on the right") {
                        Row {
                            Text("Name", Modifier.weight(1f))
                            Text("Value")
                        }
                    }
                    Section("User model with nickname fallback") {
                        Text(User(name = "Marina", nickname = null).label)
                    }
                }
            }
        }
    }
}

@Composable
private fun Section(title: String, content: @Composable () -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text(title, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        content()
    }
}
