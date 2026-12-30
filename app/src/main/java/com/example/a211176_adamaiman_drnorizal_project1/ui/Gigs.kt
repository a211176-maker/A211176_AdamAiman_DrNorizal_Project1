package com.example.a211176_adamaiman_drnorizal_project1.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.a211176_adamaiman_drnorizal_project1.data.Gig
import com.example.a211176_adamaiman_drnorizal_project1.data.SampleData
import com.example.a211176_adamaiman_drnorizal_project1.ui.theme.A211176_AdamAiman_DrNorizal_Project1Theme

@Composable
fun GigScreen(
    myGigs: List<Gig>,
    availableGigs: List<Gig>,
    onGigClick: (Gig) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = androidx.compose.foundation.layout.PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        if (myGigs.isNotEmpty()) {
            item { Text("My Gigs", style = MaterialTheme.typography.headlineMedium) }
            items(myGigs, key = { "my-${it.id}" }) { gig ->
                GigCard(gig = gig, onClick = { onGigClick(gig) })
            }
        }

        item { Text("Available Gigs", style = MaterialTheme.typography.headlineMedium) }
        if (availableGigs.isEmpty()) {
            item { Text("No more gigs right now.", style = MaterialTheme.typography.bodyMedium) }
        }
        items(availableGigs, key = { "avail-${it.id}" }) { gig ->
            GigCard(gig = gig, onClick = { onGigClick(gig) })
        }
    }
}

@Composable
private fun GigCard(gig: Gig, onClick: () -> Unit) {
    Card(onClick = onClick, modifier = Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    gig.title,
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.weight(1f)
                )
                Text(
                    "RM %.0f".format(gig.pay),
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.primary
                )
            }
            Text(
                "${gig.location} • ${gig.distance}",
                style = MaterialTheme.typography.bodyMedium
            )
            Text(gig.hours, style = MaterialTheme.typography.bodySmall)
        }
    }
}