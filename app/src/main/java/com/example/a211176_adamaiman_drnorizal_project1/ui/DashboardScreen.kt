package com.example.a211176_adamaiman_drnorizal_project1.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.ReceiptLong
import androidx.compose.material.icons.filled.Work
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.material3.Surface
import androidx.compose.ui.graphics.vector.ImageVector
import com.example.a211176_adamaiman_drnorizal_project1.ui.theme.A211176_AdamAiman_DrNorizal_Project1Theme

@Composable
fun DashboardScreen(
    modifier: Modifier = Modifier,
    totalMoney: Double = 0.0,
    onSavingClick: () -> Unit = {},
    onTransactionClick: () -> Unit = {},
    onGigsClick: () -> Unit = {},
    onHistoryClick: () -> Unit = {}
) {
    DashboardHome(
        modifier = modifier,
        totalMoney = totalMoney,
        onSavingClick = onSavingClick,
        onTransactionClick = onTransactionClick,
        onGigsClick = onGigsClick,
        onHistoryClick = onHistoryClick
    )
}

@Composable
fun DashboardHome(
    modifier: Modifier = Modifier,
    totalMoney: Double,
    onSavingClick: () -> Unit,
    onTransactionClick: () -> Unit,
    onGigsClick: () -> Unit,
    onHistoryClick: () -> Unit
) {
    Column (
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    )  {
        Text(
            text = "Ahoy, Matey!",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(Modifier.height(25.dp))

        Card(
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(top = 25.dp, bottom = 25.dp, start = 15.dp, end = 15.dp)
            ) {
                Text(
                    text = "Total Balance",
                    style = MaterialTheme.typography.labelLarge
                )
                Text(
                    text = "RM %.2f".format(totalMoney),
                    style = MaterialTheme.typography.headlineLarge
                )
            }
        }

        Spacer(Modifier.weight(1f))

        Button(
            onClick = onSavingClick,
            modifier = Modifier
                .fillMaxWidth()
                .height(96.dp)
        ) {
            Text(
                text = "Track Your Saving",
                style = MaterialTheme.typography.titleLarge
            )
        }

        Spacer(Modifier.weight(1f))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            DashboardAction(
                "Transaction",
                Icons.Default.ReceiptLong,
                onTransactionClick
            )
            DashboardAction(
                "Gigs",
                Icons.Default.Work,
                onGigsClick
            )
            DashboardAction(
                "History",
                Icons.Default.History,
                onHistoryClick
            )
        }
    }
}

@Composable
fun DashboardAction(
    label: String,
    icon: ImageVector,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        FilledTonalIconButton(
            onClick = onClick,
            modifier = Modifier.size(64.dp)
        ) {
            Icon(icon, contentDescription = label, modifier = Modifier.size(28.dp))
        }
        Spacer(Modifier.height(4.dp))
        Text(label, style = MaterialTheme.typography.labelMedium)
    }
}

@Preview(showBackground = true)
@Composable
fun DashboardHomePreview() {
    A211176_AdamAiman_DrNorizal_Project1Theme {
        Surface {
            DashboardHome(
                totalMoney = 1250.50,
                onSavingClick = {},
                onTransactionClick = {},
                onGigsClick = {},
                onHistoryClick = {}
            )
        }
    }
}