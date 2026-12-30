package com.example.a211176_adamaiman_drnorizal_project1.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.a211176_adamaiman_drnorizal_project1.ui.theme.A211176_AdamAiman_DrNorizal_Project1Theme

@Composable
fun SavingScreen(
    totalMoney: Double,
    bankName: String = "Main Bank",
    onConfirm: (Double) -> Unit = {},
    modifier: Modifier = Modifier
) {
    var percentInput by rememberSaveable { mutableStateOf("") }

    val percent = percentInput.toDoubleOrNull()
    val saveAmount = percent
        ?.takeIf { it in 0.0..100.0 }
        ?.let { totalMoney * it / 100 }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text("Track Your Saving", style = MaterialTheme.typography.headlineMedium)

        Spacer(Modifier.height(16.dp))

        Card(modifier = Modifier.fillMaxWidth()) {
            Column(Modifier.padding(20.dp)) {
                Text("Available Balance", style = MaterialTheme.typography.labelLarge)
                Text(
                    "RM %.2f".format(totalMoney),
                    style = MaterialTheme.typography.headlineLarge
                )
            }
        }

        Spacer(Modifier.height(24.dp))

        OutlinedTextField(
            value = percentInput,
            onValueChange = { new ->
                if (new.matches(Regex("""\d{0,3}(\.\d{0,2})?"""))) percentInput = new
            },
            label = { Text("Percentage to save") },
            suffix = { Text("%") },
            singleLine = true,
            isError = percent != null && percent > 100,
            supportingText = {
                if (percent != null && percent > 100) Text("Cannot be more than 100%")
            },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(16.dp))

        if (saveAmount != null) {
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(Modifier.padding(20.dp)) {
                    Text("Amount to save", style = MaterialTheme.typography.labelLarge)
                    Text(
                        "RM %.2f".format(saveAmount),
                        style = MaterialTheme.typography.headlineLarge
                    )

                    Spacer(Modifier.height(12.dp))

                    Text("Transfer to", style = MaterialTheme.typography.labelLarge)
                    Text(bankName, style = MaterialTheme.typography.titleLarge)

                    Spacer(Modifier.height(12.dp))

                    Text(
                        "Remaining: RM %.2f".format(totalMoney - saveAmount),
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }
            Spacer(Modifier.height(16.dp))
            Button(
                onClick = { onConfirm(saveAmount) },
                modifier = Modifier.fillMaxWidth()
            ) { Text("Confirm") }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun SavingScreenPreview() {
    A211176_AdamAiman_DrNorizal_Project1Theme {
        Surface {
            SavingScreen(totalMoney = 100.50)
        }
    }
}