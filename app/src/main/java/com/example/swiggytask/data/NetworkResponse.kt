package com.example.swiggytask.data

import com.example.swiggytask.model.MovieSearchResult

sealed class NetworkResponse {

    data class Success(
        val data: MovieSearchResult
    ): NetworkResponse()

    data class Error(
        val errorMessage: String
    ): NetworkResponse()
}