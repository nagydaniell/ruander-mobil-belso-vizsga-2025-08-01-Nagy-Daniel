package com.example.ruander_mobil_belso_vizsga_2025_08_01_nagy_daniel.ui.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.ruander_mobil_belso_vizsga_2025_08_01_nagy_daniel.dto.BicycleDto
import com.example.ruander_mobil_belso_vizsga_2025_08_01_nagy_daniel.ui.theme.DeleteRed
import com.example.ruander_mobil_belso_vizsga_2025_08_01_nagy_daniel.ui.theme.EditGreen

@Composable
fun BicycleCard(
    bicycle: BicycleDto,
    onEdit: () -> Unit,
    onDelete: () -> Unit
){
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("${bicycle.id} ${bicycle.manufacturer}", style = MaterialTheme.typography.titleMedium)
            Spacer(modifier = Modifier.height(4.dp))
            Text(bicycle.model)
            Text(bicycle.netPrize.toString())
            Text("Állapot: ${if(bicycle.isActive) "Aktív" else "Inkatív"}")

            Row(
                modifier = Modifier.fillMaxWidth().padding(top=8.dp),
                horizontalArrangement = Arrangement.End
            ) {
                IconButton(onClick = onEdit) {
                    Icon(
                        imageVector = Icons.Default.Edit,
                        contentDescription = "Szerkesztés",
                        tint = EditGreen
                    )
                }
                IconButton(onClick = onDelete) {
                    Icon(
                        imageVector = Icons.Default.Delete,
                        contentDescription = "Törlés",
                        tint = DeleteRed
                    )
                }
            }
        }
    }
}