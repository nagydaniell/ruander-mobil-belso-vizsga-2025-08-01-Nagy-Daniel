package com.example.ruander_mobil_belso_vizsga_2025_08_01_nagy_daniel.ui.component

import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.ruander_mobil_belso_vizsga_2025_08_01_nagy_daniel.ui.theme.DeleteRed

@Composable
fun DeleteButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Button(
        onClick = onClick,
        modifier = modifier,
        colors = ButtonDefaults.buttonColors(
            containerColor = DeleteRed
        )
    ) {
        Text("Törlés")
    }
}