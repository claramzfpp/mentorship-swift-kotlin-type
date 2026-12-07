package com.example.mentorshipapp

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.example.mentorshipapp.data.InMemoryProfileRepository
import com.example.mentorshipapp.domain.ProfileRepository
import com.example.mentorshipapp.ui.AppNavigation
import com.example.mentorshipapp.ui.AppTheme
import com.example.mentorshipapp.ui.DeepLinkEvent

// Article 4, section 8.1
class MainActivity : ComponentActivity() {
    // The app uses the fake repository; swap in RemoteProfileRepository() for a real API.
    private val repository: ProfileRepository = InMemoryProfileRepository()

    private var newDeepLink by mutableStateOf<DeepLinkEvent?>(null)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val launchIntent = intent
        setContent {
            AppTheme {
                AppNavigation(
                    repository = repository,
                    launchIntent = launchIntent,
                    newDeepLink = newDeepLink
                )
            }
        }
    }

    // Article 4, section 6.2: with launchMode singleTask the link arrives here, not in onCreate.
    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        setIntent(intent)
        newDeepLink = DeepLinkEvent(intent)
    }
}
