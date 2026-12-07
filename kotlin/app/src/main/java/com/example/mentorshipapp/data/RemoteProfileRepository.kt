package com.example.mentorshipapp.data

import com.example.mentorshipapp.domain.ApiError
import com.example.mentorshipapp.domain.Page
import com.example.mentorshipapp.domain.Profile
import com.example.mentorshipapp.domain.ProfileRepository
import kotlinx.serialization.SerializationException
import retrofit2.HttpException

// Article 3, sections 4 and 6.4. The api.example.com API is fictitious:
// to actually run the app, use InMemoryProfileRepository.
class RemoteProfileRepository(private val api: ProfileApi = createProfileApi()) : ProfileRepository {

    override suspend fun profile(id: String): Profile =
        call { api.getProfile(id).toDomain() }

    override suspend fun profiles(offset: Int, limit: Int): Page<Profile> = call {
        val dto = api.getProfiles(offset, limit)
        Page(
            items = dto.items.map { it.toDomain() },
            hasMore = offset + dto.items.size < dto.total
        )
    }

    // Retrofit-specific exceptions are translated so they never leak into the domain.
    // Network failures (IOException) and cancellation propagate unchanged.
    private inline fun <T> call(block: () -> T): T = try {
        block()
    } catch (e: HttpException) {
        throw ApiError.Http(e.code())
    } catch (e: SerializationException) {
        throw ApiError.InvalidResponse
    }
}
