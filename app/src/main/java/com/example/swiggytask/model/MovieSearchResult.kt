package com.example.swiggytask.model

import com.google.gson.annotations.SerializedName

data class MovieSearchResult(
    @SerializedName("Search") val listOfMovies: List<MovieDetail>
)
