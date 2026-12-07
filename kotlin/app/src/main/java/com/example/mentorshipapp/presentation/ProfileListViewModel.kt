package com.example.mentorshipapp.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mentorshipapp.domain.Profile
import com.example.mentorshipapp.domain.ProfileRepository
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

// Article 3, section 8.1
data class ProfileListState(
    val profiles: List<Profile> = emptyList(),
    val isLoading: Boolean = true,        // first page
    val isLoadingMore: Boolean = false,   // next pages
    val error: String? = null,
    val hasMore: Boolean = true
)

class ProfileListViewModel(private val repository: ProfileRepository) : ViewModel() {
    private val _state = MutableStateFlow(ProfileListState())
    val state: StateFlow<ProfileListState> = _state.asStateFlow()

    private var nextOffset = 0
    private var job: Job? = null

    init {
        loadNextPage()
    }

    // Guards (Article 3, section 6.6): has more, one request at a time,
    // an error keeps the list, and there is no automatic retry (the UI calls this again).
    fun loadNextPage() {
        if (job?.isActive == true || !_state.value.hasMore) return

        job = viewModelScope.launch {
            _state.update {
                it.copy(
                    isLoading = it.profiles.isEmpty(),
                    isLoadingMore = it.profiles.isNotEmpty(),
                    error = null
                )
            }
            try {
                val page = repository.profiles(nextOffset, PAGE_SIZE)
                nextOffset += page.items.size
                _state.update {
                    it.copy(
                        profiles = it.profiles + page.items,
                        hasMore = page.hasMore,
                        isLoading = false,
                        isLoadingMore = false
                    )
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _state.update {
                    it.copy(
                        isLoading = false,
                        isLoadingMore = false,
                        error = "Could not load the profiles."
                    )
                }
            }
        }
    }

    private companion object {
        const val PAGE_SIZE = 20
    }
}
