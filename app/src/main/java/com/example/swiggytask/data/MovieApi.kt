package com.example.swiggytask.data

import com.example.swiggytask.model.MovieSearchResult
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface MovieApi {

    @GET("/")
    suspend fun fetchMovies(
        @Query("apikey") apiKey: String,
        @Query("s") searchQuery: String,
        @Query("page") pageNumber: Int
    ): Response<MovieSearchResult>
}