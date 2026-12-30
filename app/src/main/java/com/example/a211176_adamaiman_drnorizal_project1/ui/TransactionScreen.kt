package com.example.a211176_adamaiman_drnorizal_project1.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.a211176_adamaiman_drnorizal_project1.ui.theme.A211176_AdamAiman_DrNorizal_Project1Theme

private val favouriteAccounts = listOf("TNG eWallet", "GrabPay", "Maybank", "CIMB")

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun TransactionScreen(
    presetAmount: String? = null,
    presetDestination: String? = null,
    onConfirm: (destination: String, amount: Double) -> Unit = { _, _ -> },
    modifier: Modifier = Modifier
) {
    val fromSaving = presetDestination != null

    var destination by rememberSaveable { mutableStateOf(presetDestination ?: "") }
    var amountInput by rememberSaveable { mutableStateOf(presetAmount ?: "") }

    val amount = amountInput.toDoubleOrNull()
    val canConfirm = destination.isNotBlank() && amount != null && amount > 0

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            if (fromSaving) "Confirm Saving Transfer" else "Add Transaction",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(Modifier.height(24.dp))

        OutlinedTextField(
            value = destination,
            onValueChange = { destination = it },
            label = { Text("Transfer to") },
            singleLine = true,
            readOnly = fromSaving,
            modifier = Modifier.fillMaxWidth()
        )

        if (!fromSaving) {
            Spacer(Modifier.height(8.dp))
            Text("Favourites", style = MaterialTheme.typography.labelLarge)
            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                favouriteAccounts.forEach { account ->
                    FilterChip(
                        selected = destination == account,
                        onClick = { destination = account },
                        label = { Text(account) }
                    )
                }
            }
        }

        Spacer(Modifier.height(16.dp))

        OutlinedTextField(
            value = amountInput,
            onValueChange = { new ->
                if (new.matches(Regex("""\d{0,9}(\.\d{0,2})?"""))) amountInput = new
            },
            label = { Text("Amount") },
            prefix = { Text("RM ") },
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.weight(1f))

        Button(
            onClick = { onConfirm(destination, amount!!) },
            enabled = canConfirm,
            modifier = Modifier.fillMaxWidth().height(56.dp)
        ) {
            Text("Confirm Transfer")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun TransactionScreenPreview() {
    A211176_AdamAiman_DrNorizal_Project1Theme {
        Surface { TransactionScreen() }
    }
}

@Preview(showBackground = true)
@Composable
fun TransactionFromSavingPreview() {
    A211176_AdamAiman_DrNorizal_Project1Theme {
        Surface { TransactionScreen(presetAmount = "250.00", presetDestination = "Maybank") }
    }
}