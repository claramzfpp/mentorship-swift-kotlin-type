package com.example.mentorshipapp.domain

// Article 3, section 4
sealed class ApiError(message: String) : Exception(message) {
    class Http(val status: Int) : ApiError("HTTP $status")
    object InvalidResponse : ApiError("Invalid response")
}

/** The domain depends on this interface only; implementations live in the data layer. */
interface ProfileRepository {
    suspend fun profile(id: String): Profile
    suspend fun profiles(offset: Int, limit: Int): Page<Profile>
}
