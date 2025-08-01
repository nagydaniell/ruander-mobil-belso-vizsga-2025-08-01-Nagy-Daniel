package com.example.ruander_mobil_belso_vizsga_2025_08_01_nagy_daniel.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.ruander_mobil_belso_vizsga_2025_08_01_nagy_daniel.dto.BicycleDto
import com.example.ruander_mobil_belso_vizsga_2025_08_01_nagy_daniel.ui.component.BicycleCard
import com.example.ruander_mobil_belso_vizsga_2025_08_01_nagy_daniel.ui.dialog.ConfirmDeleteDialog
import com.example.ruander_mobil_belso_vizsga_2025_08_01_nagy_daniel.viewModel.BicycleViewModel

@Composable
fun BicycleListScreen(
    viewModel: BicycleViewModel,
    onAddClicked: () -> Unit,
    onEditClicked: (BicycleDto) -> Unit,
    onDeleteClicked: (BicycleDto) -> Unit
) {
    val state by viewModel.state.collectAsState()
    val bicycleList = state.bicycles

    var bicycleToDelete by remember { mutableStateOf<BicycleDto?>(null) }
    var showDialog by remember { mutableStateOf(false) }

    Box(modifier = Modifier.fillMaxSize()) {
        if (state.isLoading) {
            CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize().padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(bicycleList) { bicycleDto ->
                    BicycleCard(
                        bicycle = bicycleDto,
                        onEdit = {onEditClicked(bicycleDto)},
                        onDelete = {
                            bicycleToDelete = bicycleDto
                            showDialog = true
                        }
                    )
                }
            }
        }
    }

    if (showDialog && bicycleToDelete != null) {
        ConfirmDeleteDialog(
            text = "Biztosan törlöd a(z) ${bicycleToDelete!!.model} terméket?",
            onConfirm = {
                onDeleteClicked(bicycleToDelete!!)
                showDialog = false
            },
            onDismiss = { showDialog = false }
        )
    }
}