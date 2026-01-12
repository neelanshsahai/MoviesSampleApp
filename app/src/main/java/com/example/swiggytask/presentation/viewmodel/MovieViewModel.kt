package com.example.swiggytask.presentation.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.swiggytask.data.NetworkResponse
import com.example.swiggytask.domain.MovieRepository
import com.example.swiggytask.model.MovieSearchResult
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MovieViewModel @Inject constructor(
    private val movieRepository: MovieRepository
): ViewModel() {

    private val _uiState = MutableStateFlow(MovieUiState())
    val uiState = _uiState.asStateFlow()

    fun fetchMovies(
        query: String,
        pageNo: Int,
    ) {
        _uiState.update { MovieUiState(isLoading = true) }

        viewModelScope.launch {
            val response = movieRepository.fetchMovies(
                query = query,
                pageNo = pageNo,
            )

            when (response) {
                is NetworkResponse.Success -> {
                    _uiState.update { MovieUiState(data = response.data) }
                }

                is NetworkResponse.Error -> {
                    _uiState.update { MovieUiState(errorMessage = response.errorMessage) }
                }
            }
        }
    }
}

data class MovieUiState(
    val isLoading: Boolean = false,
    val data: MovieSearchResult? = null,
    val errorMessage: String = "",
)
