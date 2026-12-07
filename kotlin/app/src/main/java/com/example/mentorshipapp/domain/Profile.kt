package com.example.mentorshipapp.domain

// Article 2, section 7.1
data class Profile(
    val id: String,
    val name: String,
    val role: String,
    val tag: String,
    val avatarUrl: String?
)

// Article 3, section 6.4
data class Page<T>(val items: List<T>, val hasMore: Boolean)
