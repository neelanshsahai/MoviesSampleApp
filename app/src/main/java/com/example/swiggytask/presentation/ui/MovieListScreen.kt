package com.example.swiggytask.presentation.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.example.swiggytask.presentation.theme.SwiggyTaskTheme
import com.example.swiggytask.presentation.viewmodel.MovieUiState
import com.example.swiggytask.presentation.viewmodel.MovieViewModel


@Composable
fun MovieListScreen(
    modifier: Modifier = Modifier,
) {
    var value by remember { mutableStateOf("") }
    val viewModel = hiltViewModel<MovieViewModel>()
    val uiState = viewModel.uiState.collectAsState().value

    MovieListScreen(
        value = value,
        onValueChange = { value = it },
        fetchMovies = viewModel::fetchMovies,
        uiState = uiState,
        modifier = modifier,
    )
}

@Composable
fun MovieListScreen(
    value: String,
    onValueChange: (String) -> Unit,
    fetchMovies: (String, Int) -> Unit,
    uiState: MovieUiState,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier.fillMaxSize().padding(16.dp)
    ) {
        TextField(
            modifier = Modifier.fillMaxWidth(),
            value = value,
            onValueChange = onValueChange,
        )

        Button(
            modifier = Modifier.fillMaxWidth(),
            onClick = { fetchMovies(value, 1) }
        ) { Text("Search") }

        LazyColumn {
            items(uiState.data?.listOfMovies ?: listOf()) { movieDetails ->
                MovieListItem(title = movieDetails.title)
            }
        }
    }

    if (uiState.isLoading) {
        MyLoader()
    }
}

@Preview(showBackground = true)
@Composable
fun ListReview() {
    SwiggyTaskTheme {
        MovieListScreen()
    }
}