package com.example.mentorshipapp.data

import com.example.mentorshipapp.domain.ApiError
import com.example.mentorshipapp.domain.Page
import com.example.mentorshipapp.domain.Profile
import com.example.mentorshipapp.domain.ProfileRepository
import kotlinx.coroutines.delay

/**
 * Fake server so the example runs without a network: 134 profiles (the `total` from Article 3)
 * with simulated latency. The first fetch at [failOnceAtOffset] fails once,
 * so the "Try again" footer can be seen.
 */
class InMemoryProfileRepository(
    total: Int = 134,
    private val latencyMillis: Long = 500,
    private val failOnceAtOffset: Int? = 40
) : ProfileRepository {

    private val all: List<Profile> = List(total) { i ->
        Profile(
            id = i.toString(),
            name = "${NAMES[i % NAMES.size]} #$i",
            role = ROLES[i % ROLES.size],
            tag = TAGS[i % TAGS.size],
            avatarUrl = null // no network: ProfileCard shows the placeholder
        )
    }

    @Volatile
    private var alreadyFailed = false

    override suspend fun profile(id: String): Profile {
        delay(latencyMillis)
        return all.firstOrNull { it.id == id } ?: throw ApiError.Http(404)
    }

    override suspend fun profiles(offset: Int, limit: Int): Page<Profile> {
        delay(latencyMillis)
        if (offset == failOnceAtOffset && !alreadyFailed) {
            alreadyFailed = true
            throw ApiError.Http(503)
        }
        val items = all.drop(offset).take(limit)
        return Page(items = items, hasMore = offset + items.size < all.size)
    }

    private companion object {
        val NAMES = listOf("Marina Costa", "Caio Silva", "Ana Souza", "Bruno Lima", "Carla Dias", "Diego Alves")
        val ROLES = listOf("Software engineer", "Designer", "Tech Lead", "QA", "Product Manager")
        val TAGS = listOf("Mentor", "Mentee", "Guest")
    }
}
