package com.example.mentorshipapp.data

import com.example.mentorshipapp.domain.Profile
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

// Article 3, section 3
@Serializable
data class ProfileDto(
    val id: String,
    @SerialName("full_name") val fullName: String,
    @SerialName("job_title") val jobTitle: String,
    val tag: String,
    @SerialName("avatar_url") val avatarUrl: String
)

@Serializable
data class ProfilePageDto(val items: List<ProfileDto>, val total: Int)

// An empty URL from the server means "no avatar": the UI then shows the placeholder.
fun ProfileDto.toDomain() = Profile(
    id = id,
    name = fullName,
    role = jobTitle,
    tag = tag,
    avatarUrl = avatarUrl.takeIf { it.isNotBlank() }
)
