package com.example.mentorshipapp.lessons

import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue

// Article 1, sections 2, 5 and 8 / Article 2, section 1

@Composable
fun Greeting() {
    Text("Hello!")
}

@Composable
fun Counter() {
    var count by remember { mutableIntStateOf(0) }
    Row {
        Button(onClick = { count++ }) { Text("Clicks: $count") }
    }
}

data class User(val name: String, val nickname: String? = null) {
    val label: String get() = nickname ?: name
}

enum class Tone { Success, Error }

sealed interface ViewState<out T> {
    data object Loading : ViewState<Nothing>
    data class Success<T>(val data: T) : ViewState<T>
    data class Error(val message: String) : ViewState<Nothing>
}
