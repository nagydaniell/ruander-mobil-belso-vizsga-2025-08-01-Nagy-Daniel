package com.example.ruander_mobil_belso_vizsga_2025_08_01_nagy_daniel.ui.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Save
import androidx.compose.material3.DrawerState
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

@Composable
fun AppDrawer(
    currentScreen: String,
    onScreenSelected: (String) -> Unit,
    onCloseDrawer: () -> Unit,
    scope: CoroutineScope,
    drawerState: DrawerState
){
    ModalDrawerSheet {
        Row (
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ){
            Text(
                text = "Menü",
                style = MaterialTheme.typography.titleLarge
            )
            IconButton(
                onClick = { scope.launch { drawerState.close() } }
            ) {
                Icon(Icons.Default.Close, contentDescription = "Bezárás")
            }
        }

        HorizontalDivider()

        NavigationDrawerItem(
            label = { Text("Termékek") },
            icon = {
                Icon(Icons.AutoMirrored.Filled.List, contentDescription = "Termékek")
            },
            selected = currentScreen == "list",
            onClick = {
                scope.launch { drawerState.close() }
                onScreenSelected("list")
            }
        )

        NavigationDrawerItem(
            label = { Text("Új termék") },
            icon = {
                Icon(Icons.Default.Save, contentDescription = "Új termék")
            },
            selected = currentScreen == "add",
            onClick = {
                scope.launch { drawerState.close() }
                onScreenSelected("add")
            }
        )
    }
}