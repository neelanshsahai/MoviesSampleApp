package com.example.swiggytask.presentation.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun MovieListItem(
    title: String,
) {
    Row(
        modifier = Modifier
            .padding(vertical = 4.dp)
            .background(Color.LightGray)
            .padding(horizontal = 16.dp)
            .fillMaxWidth()
            .height(64.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(title)

        Text(">")
    }
}

@Preview(showBackground = true)
@Composable
fun ItemPreview() {
    MovieListItem(
        title = "Star Wars"
    )
}