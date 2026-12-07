package com.example.mentorshipapp.ui

import android.content.Intent
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberDecoratedNavEntries
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import com.example.mentorshipapp.domain.ProfileRepository
import com.example.mentorshipapp.presentation.ProfileListViewModel
import com.example.mentorshipapp.presentation.ProfileViewModel

/** A deep link received while the app is already running (onNewIntent). */
class DeepLinkEvent(val intent: Intent)

// Article 4, sections 5 and 6.2: two tabs, one back stack per tab, and deep link myapp://profiles/42
@Composable
fun AppNavigation(
    repository: ProfileRepository,
    launchIntent: Intent?,
    newDeepLink: DeepLinkEvent?
) {
    var selected by rememberSaveable { mutableStateOf(AppTab.Profiles) }
    val profilesStack = rememberNavBackStack(*initialKeys(launchIntent))
    val settingsStack = rememberNavBackStack(SettingsHome)

    // Deep link with the app already open: replace the Profiles stack and select that tab.
    LaunchedEffect(newDeepLink) {
        if (newDeepLink != null) {
            profilesStack.clear()
            profilesStack.addAll(initialKeys(newDeepLink.intent))
            selected = AppTab.Profiles
        }
    }

    val provider = entryProvider<NavKey> {
        entry<ProfileList> {
            ProfileListScreen(
                onOpen = { id ->
                    // Ignore a double tap that would push the same detail twice.
                    if (profilesStack.lastOrNull() != ProfileDetail(id)) profilesStack.add(ProfileDetail(id))
                },
                viewModel = viewModel { ProfileListViewModel(repository) }
            )
        }
        entry<ProfileDetail> { key ->
            ProfileScreen(
                id = key.id,
                viewModel = viewModel { ProfileViewModel(repository) },
                onBack = { profilesStack.pop() }
            )
        }
        entry<SettingsHome> { SettingsScreen() }
    }

    // Both tabs' entries stay decorated at all times, so switching tabs does not clear the
    // ViewModels or saved state of the tab that leaves (a gap in Article 4, section 5).
    val profilesEntries = rememberTabEntries(profilesStack, provider)
    val settingsEntries = rememberTabEntries(settingsStack, provider)
    val activeStack = if (selected == AppTab.Profiles) profilesStack else settingsStack
    val activeEntries = if (selected == AppTab.Profiles) profilesEntries else settingsEntries

    Scaffold(
        bottomBar = {
            NavigationBar {
                AppTab.entries.forEach { tab ->
                    NavigationBarItem(
                        selected = selected == tab,
                        onClick = { selected = tab },
                        icon = { Icon(tab.icon, contentDescription = null) },
                        label = { Text(tab.label) }
                    )
                }
            }
        },
        // Each screen draws its own top bar and handles the status bar inset.
        contentWindowInsets = WindowInsets(0)
    ) { innerPadding ->
        NavDisplay(
            entries = activeEntries,
            modifier = Modifier.padding(innerPadding),
            onBack = { activeStack.pop() }
        )
    }
}

@Composable
private fun rememberTabEntries(
    backStack: NavBackStack<NavKey>,
    provider: (NavKey) -> NavEntry<NavKey>
): List<NavEntry<NavKey>> = rememberDecoratedNavEntries(
    backStack = backStack,
    entryDecorators = listOf(
        rememberSaveableStateHolderNavEntryDecorator(),
        rememberViewModelStoreNavEntryDecorator()
    ),
    entryProvider = provider
)

// The root entry stays: removing it would leave the tab with an empty (blank) stack.
private fun NavBackStack<NavKey>.pop() {
    if (size > 1) removeLastOrNull()
}
