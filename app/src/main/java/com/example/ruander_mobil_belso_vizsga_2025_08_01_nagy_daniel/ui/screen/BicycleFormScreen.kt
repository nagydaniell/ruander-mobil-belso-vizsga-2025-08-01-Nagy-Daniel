package com.example.ruander_mobil_belso_vizsga_2025_08_01_nagy_daniel.ui.screen

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Checkbox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.ruander_mobil_belso_vizsga_2025_08_01_nagy_daniel.dto.BicycleDto
import com.example.ruander_mobil_belso_vizsga_2025_08_01_nagy_daniel.ui.component.CancelButton
import com.example.ruander_mobil_belso_vizsga_2025_08_01_nagy_daniel.ui.component.SaveButton
import com.example.ruander_mobil_belso_vizsga_2025_08_01_nagy_daniel.ui.state.FieldState
import com.example.ruander_mobil_belso_vizsga_2025_08_01_nagy_daniel.validation.ManufacturerInputValidator
import com.example.ruander_mobil_belso_vizsga_2025_08_01_nagy_daniel.validation.ModelInputValidator
import com.example.ruander_mobil_belso_vizsga_2025_08_01_nagy_daniel.validation.NetPrizeInputValidator
import com.example.ruander_mobil_belso_vizsga_2025_08_01_nagy_daniel.validation.errorMessage
import com.example.ruander_mobil_belso_vizsga_2025_08_01_nagy_daniel.viewModel.BicycleViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BicycleFormScreen(
    viewModel: BicycleViewModel,
    onBack: () -> Unit,
    existingBicycle: BicycleDto? = null,
    onSave: (BicycleDto) -> Unit
){
    var manufacturer by remember { mutableStateOf(FieldState("")) }
    var model by remember { mutableStateOf(FieldState("")) }
    var netPrize by remember { mutableStateOf(FieldState("")) }
    var isActive by remember { mutableStateOf(true) }
    var isDeleted by remember { mutableStateOf(false) }

    val manufacturerValidator = remember { ManufacturerInputValidator("Gyártó", minLength = 2) }
    val modelValidator = remember { ModelInputValidator("Modell", minLength = 3) }
    val netPrizeValidator = remember { NetPrizeInputValidator("Nettó ár", minPrize = 0, maxPrize = 10_000_000) }

    var manufacturerError by remember { mutableStateOf<String?>(null) }
    var modelError by remember { mutableStateOf<String?>(null) }

    LaunchedEffect(existingBicycle) {
        if (existingBicycle != null){
            manufacturer = FieldState(
                existingBicycle.manufacturer,
                touched = true,
                error = manufacturerValidator.validate(existingBicycle.manufacturer).errorMessage
            )
            model = FieldState(
                existingBicycle.model,
                touched = true,
                error = modelValidator.validate(existingBicycle.model).errorMessage
            )
            isActive = existingBicycle.isActive
            isDeleted = existingBicycle.isDeleted
        }
    }

    val isFormValid by remember (
        manufacturer, model, netPrize, isActive, isDeleted
    ){
        derivedStateOf {
            manufacturer.error == null && manufacturer.value.length >= 2 &&
                    model.error == null && model.value.length >= 3
        }
    }

    Column(
        modifier = Modifier
            .padding(16.dp)
            .fillMaxWidth()
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ){
        Text(
            text = if (existingBicycle == null) "Új termék hozzáadása" else "Termék szerkesztése",
            style = MaterialTheme.typography.titleLarge
        )

        OutlinedTextField(
            value = manufacturer.value,
            onValueChange = {
                val result = manufacturerValidator.validate(it)
                manufacturer = manufacturer.copy(
                    value = it,
                    touched = true,
                    error = result.errorMessage
                )
            },
            label = { Text("Gyártó") },
            isError = manufacturer.touched && manufacturer.error != null,
            supportingText = {

                if (manufacturer.touched && manufacturer.error != null) {
                    Text(manufacturer.error!!, color = MaterialTheme.colorScheme.error)
                }

            },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = model.value,
            onValueChange = {
                val result = modelValidator.validate(it)
                model = model.copy(
                    value = it,
                    touched = true,
                    error = result.errorMessage
                )
            },
            label = { Text("Model") },
            isError = model.touched && model.error != null,
            supportingText = {

                if (model.touched && model.error != null) {
                    Text(model.error!!, color = MaterialTheme.colorScheme.error)
                }

            },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = netPrize.value,
            onValueChange = {
                netPrize = netPrize.copy(
                    value = it,
                    touched = true,
                )
            },
            label = { Text("Nettó Ár") },
            isError = netPrize.touched && netPrize.error != null,
            supportingText = {

                if (netPrize.touched && netPrize.error != null) {
                    Text(netPrize.error!!, color = MaterialTheme.colorScheme.error)
                }

            },
            modifier = Modifier.fillMaxWidth()
        )

        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxWidth()
                .clickable { isActive = !isActive }
                .padding(vertical = 2.dp),
            horizontalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            Checkbox(
                checked = isActive,
                onCheckedChange = { isActive = it }
            )
            Text("Aktív")
        }

        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxWidth()
                .clickable { isDeleted = !isDeleted }
                .padding(vertical = 2.dp),
            horizontalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            Checkbox(
                checked = isDeleted,
                onCheckedChange = { isDeleted = it }
            )
            Text("Törölt")
        }

        Row(
            modifier = Modifier
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            SaveButton(
                onClick = {
                    manufacturer = manufacturer.copy(error = manufacturerValidator.validate(manufacturer.value).errorMessage, touched = true)
                    model = model.copy(error = modelValidator.validate(model.value).errorMessage, touched = true)
                    netPrize = netPrize.copy()

                    if (isFormValid) {
                        val bicycleDto = BicycleDto(
                            id = existingBicycle?.id ?: 0,
                            manufacturer = manufacturer.value,
                            model = model.value,
                            netPrize = netPrize.value,
                            isActive = isActive,
                            isDeleted = isDeleted
                        )
                        onSave(bicycleDto)
                        onBack()
                    }
                },
                enabled = isFormValid,
                modifier = Modifier.weight(1f), //egyenlő elosztás
            )
            CancelButton(
                onClick = onBack,
                modifier = Modifier.weight(1f), //egyenlő elosztás
            )
        }

    }
}