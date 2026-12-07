package com.example.mentorshipapp.data

import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

// Article 3, sections 3, 4 and 6.4
interface ProfileApi {
    @GET("profiles/{id}")
    suspend fun getProfile(@Path("id") id: String): ProfileDto

    @GET("profiles")
    suspend fun getProfiles(
        @Query("offset") offset: Int,
        @Query("limit") limit: Int
    ): ProfilePageDto
}

// ignoreUnknownKeys: new server fields must not break decoding (Article 3, section 3).
private val json = Json { ignoreUnknownKeys = true }

fun createProfileApi(baseUrl: String = "https://api.example.com/"): ProfileApi =
    Retrofit.Builder()
        .baseUrl(baseUrl)
        .client(OkHttpClient())
        .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
        .build()
        .create(ProfileApi::class.java)
