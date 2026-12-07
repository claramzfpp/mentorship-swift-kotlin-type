package com.example.mentorshipapp.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mentorshipapp.domain.Profile
import com.example.mentorshipapp.domain.ProfileRepository
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

// Article 3, section 5.2
data class ProfileUiState(
    val profile: Profile? = null,
    val isLoading: Boolean = true,
    val error: String? = null
)

class ProfileViewModel(private val repository: ProfileRepository) : ViewModel() {
    private val _state = MutableStateFlow(ProfileUiState())
    val state: StateFlow<ProfileUiState> = _state.asStateFlow()

    fun load(id: String) {
        viewModelScope.launch {
            _state.value = ProfileUiState(isLoading = true)
            _state.value = try {
                ProfileUiState(profile = repository.profile(id), isLoading = false)
            } catch (e: CancellationException) {
                throw e // cancellation is not an error: never turn it into UI state
            } catch (e: Exception) {
                ProfileUiState(isLoading = false, error = "Could not load the profile.")
            }
        }
    }
}
