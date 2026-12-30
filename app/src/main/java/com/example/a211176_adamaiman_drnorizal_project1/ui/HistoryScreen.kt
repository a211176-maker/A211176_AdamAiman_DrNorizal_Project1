package com.example.a211176_adamaiman_drnorizal_project1.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun HistoryScreen() {
    HistoryHome()
}

@Composable
fun HistoryHome(
    modifier: Modifier = Modifier
) {
    Column (
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    )  {
        Text(
            text = "Your Transaction History",
            style = MaterialTheme.typography.headlineMedium
        )
        Spacer(Modifier.height(25.dp))
        Card(modifier = Modifier.fillMaxWidth()) {
            Column(Modifier.padding(20.dp)) {
                Text(
                    "Ali Bin Ali",
                    style = MaterialTheme.typography.labelLarge)
                Text(
                    text = "+ RM 0.50",
                    color = Color.Blue,
                    style = MaterialTheme.typography.headlineLarge
                )
            }
        }
        Spacer(Modifier.height(25.dp))
        Card(modifier = Modifier.fillMaxWidth()) {
            Column(Modifier.padding(20.dp)) {
                Text(
                    "Ali Bin Ali",
                    style = MaterialTheme.typography.labelLarge)
                Text(
                    text = "- RM 50.50",
                    color = Color.Red,
                    style = MaterialTheme.typography.headlineLarge
                )
            }
        }
    }

}