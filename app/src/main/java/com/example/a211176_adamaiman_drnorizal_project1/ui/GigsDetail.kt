package com.example.a211176_adamaiman_drnorizal_project1.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.a211176_adamaiman_drnorizal_project1.data.Gig
import com.example.a211176_adamaiman_drnorizal_project1.data.SampleData
import com.example.a211176_adamaiman_drnorizal_project1.ui.theme.A211176_AdamAiman_DrNorizal_Project1Theme

@Composable
fun GigDetailScreen(
    gig: Gig,
    isRequested: Boolean,
    onSubmit: () -> Unit,
    onComplete: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(gig.title, style = MaterialTheme.typography.headlineMedium)

        Spacer(Modifier.height(16.dp))

        Card(modifier = Modifier.fillMaxWidth()) {
            Column(Modifier.padding(20.dp)) {
                Text("Pay", style = MaterialTheme.typography.labelLarge)
                Text(
                    "RM %.2f".format(gig.pay),
                    style = MaterialTheme.typography.headlineLarge
                )
            }
        }

        Spacer(Modifier.height(16.dp))

        DetailRow("Location", gig.location)
        DetailRow("Distance", gig.distance)
        DetailRow("Schedule", gig.hours)
        DetailRow("Description", gig.description)

        Spacer(Modifier.weight(1f))

        Button(
            onClick = if (isRequested) onComplete else onSubmit,
            modifier = Modifier.fillMaxWidth().height(56.dp)
        ) {
            Text(if (isRequested) "Complete" else "Submit Request")
        }
    }
}

@Composable
private fun DetailRow(label: String, value: String) {
    Column(Modifier.padding(vertical = 6.dp)) {
        Text(label, style = MaterialTheme.typography.labelLarge)
        Text(value, style = MaterialTheme.typography.bodyLarge)
    }
}
