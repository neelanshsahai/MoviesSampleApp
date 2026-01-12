package com.example.swiggytask.data.repository

import com.example.swiggytask.data.MovieApi
import com.example.swiggytask.data.NetworkResponse
import com.example.swiggytask.domain.MovieRepository
import com.example.swiggytask.model.MovieSearchResult
import javax.inject.Inject

class MovieRepositoryImpl @Inject constructor(
    private val movieApi: MovieApi
): MovieRepository {
    override suspend fun fetchMovies(
        query: String,
        pageNo: Int
    ): NetworkResponse {
        val response = movieApi.fetchMovies(
            "f1a43848", // TODO: To move to local properties and use as a BuildConfig field,
            searchQuery = query,
            pageNumber = pageNo,
        )

        return if (response.isSuccessful) {
            NetworkResponse.Success(
                data = response.body() ?: MovieSearchResult(listOf())
            )
        } else {
            NetworkResponse.Error(
                errorMessage = response.errorBody().toString()
            )
        }
    }
}