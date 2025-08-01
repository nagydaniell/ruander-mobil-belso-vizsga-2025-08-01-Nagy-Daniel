package com.example.ruander_mobil_belso_vizsga_2025_08_01_nagy_daniel.ui.dialog

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.ruander_mobil_belso_vizsga_2025_08_01_nagy_daniel.ui.component.CancelButton
import com.example.ruander_mobil_belso_vizsga_2025_08_01_nagy_daniel.ui.component.DeleteButton

@Composable
fun ConfirmDeleteDialog(
    title: String = "Törlés megerősítés",
    text: String,
    onConfirm: () -> Unit,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                text = title,
                fontWeight = FontWeight.Bold,
                fontSize = 20.sp
            )
        },
        text = {
            Text(
                text = text
            )
        },
        confirmButton = {
            DeleteButton(onClick = onConfirm)
        },
        dismissButton = {
            CancelButton(onClick = onDismiss)
        }
    )
}