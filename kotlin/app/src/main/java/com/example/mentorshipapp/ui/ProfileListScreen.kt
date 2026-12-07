package com.example.mentorshipapp.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.mentorshipapp.presentation.ProfileListViewModel

// Article 3, section 8.2 + Article 4, section 8.2 (item becomes clickable) and 6.1 (modal)
@Composable
fun ProfileListScreen(onOpen: (String) -> Unit, viewModel: ProfileListViewModel) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val listState = rememberLazyListState()
    var showFilters by rememberSaveable { mutableStateOf(false) }

    val nearEnd by remember {
        derivedStateOf {
            val info = listState.layoutInfo
            val lastVisible = info.visibleItemsInfo.lastOrNull()?.index ?: 0
            lastVisible >= info.totalItemsCount - 3
        }
    }

    // Keyed on the list size too: a page that arrives while still near the end must trigger the next one.
    // The error check keeps "no automatic retry": only the "Try again" button reloads after a failure
    // (without it the effect would fire again when the screen is composed anew after coming back).
    LaunchedEffect(nearEnd, state.profiles.size) {
        if (nearEnd && state.error == null) viewModel.loadNextPage()
    }

    Scaffold(
        topBar = {
            AppTopBar(
                title = "Profiles",
                actions = { TextButton(onClick = { showFilters = true }) { Text("Filters") } }
            )
        },
        contentWindowInsets = WindowInsets(0)
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            if (state.isLoading) {
                CircularProgressIndicator(Modifier.align(Alignment.Center))
            } else {
                LazyColumn(
                    state = listState,
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.fillMaxSize()
                ) {
                    items(state.profiles, key = { it.id }) { profile ->
                        ProfileCard(
                            profile = profile,
                            modifier = Modifier.clickable { onOpen(profile.id) }
                        )
                    }
                    if (state.isLoadingMore) {
                        item { CircularProgressIndicator() }
                    }
                    state.error?.let { message ->
                        item {
                            TextButton(onClick = viewModel::loadNextPage) {
                                Text("$message Try again")
                            }
                        }
                    }
                }
            }
        }
    }

    if (showFilters) {
        FiltersSheet(onClose = { showFilters = false })
    }
}
