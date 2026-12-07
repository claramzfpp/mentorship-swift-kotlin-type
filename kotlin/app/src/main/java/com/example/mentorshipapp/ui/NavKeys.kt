package com.example.mentorshipapp.ui

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

// Article 4, sections 3.1 and 5. Keys are @Serializable so the back stack survives process death.
@Serializable data object ProfileList : NavKey
@Serializable data class ProfileDetail(val id: String) : NavKey
@Serializable data object SettingsHome : NavKey

enum class AppTab(val label: String, val icon: ImageVector) {
    Profiles("Profiles", Icons.Default.Person),
    Settings("Settings", Icons.Default.Settings)
}
