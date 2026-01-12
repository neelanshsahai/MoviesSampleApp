package com.example.swiggytask.domain

import com.example.swiggytask.data.NetworkResponse

interface MovieRepository {

    suspend fun fetchMovies(
        query: String,
        pageNo: Int,
    ): NetworkResponse

}