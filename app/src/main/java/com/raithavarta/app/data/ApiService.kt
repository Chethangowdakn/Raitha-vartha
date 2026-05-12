package com.raithavarta.app.data

import retrofit2.http.GET

interface ApiService {
    @GET("advisories")
    suspend fun fetchAdvisories(): List<String>
}
