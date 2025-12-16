package com.example.scratchcard

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun TermsAndConditionsScreen(
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Terms & Conditions") },
        text = {
            Column {
                Text("Eligibility:")
                Text(
                    "Only users meeting campaign criteria are eligible.",
                    fontSize = 12.sp
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text("Non-Transferable & One-Time Use:")
                Text(
                    "Reward cannot be transferred or exchanged.",
                    fontSize = 12.sp
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text("Fraud Prevention:")
                Text(
                    "Any misuse may result in disqualification.",
                    fontSize = 12.sp
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text("Validity & Expiry:")
                Text(
                    "Offer must be redeemed within validity period.",
                    fontSize = 12.sp
                )
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss) {
                Text("OK")
            }
        }
    )
}
