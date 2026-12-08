package com.example.ternakku.uicontroller.view

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ternakku.uicontroller.viewmodel.*

@Composable
fun DetailTernakScreen(
    navigateToEditItem: (Int) -> Unit,
    navigateBack: () -> Unit,
    viewModel: DetailViewModel = viewModel(
        factory = PenyediaViewModel.Factory
    )
) {

    var showDialog by remember {
        mutableStateOf(false)
    }

    LaunchedEffect(viewModel.isDeleted) {
        if (viewModel.isDeleted) {
            navigateBack()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {

        TextButton(onClick = navigateBack) {
            Text("Kembali")
        }

        Text(
            "Detail Ternak",
            style = MaterialTheme.typography.headlineSmall
        )

        if (viewModel.isLoading) {
            CircularProgressIndicator()
        }

        viewModel.ternak?.let { data ->

            Text("Nama: ${data.nama}")
            Text("Jenis: ${data.jenis}")
            Text("Jumlah: ${data.jumlah} ekor")
            Text("Harga: Rp ${data.harga}")

            Button(
                onClick = {
                    navigateToEditItem(data.id)
                },
                enabled = !viewModel.isDeleting,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Edit Data")
            }

            OutlinedButton(
                onClick = { showDialog = true },
                enabled = !viewModel.isDeleting,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    if (viewModel.isDeleting)
                        "Menghapus..."
                    else
                        "Hapus Data"
                )
            }
        }

        if (viewModel.errorMessage.isNotEmpty()) {
            Text(
                viewModel.errorMessage,
                color = MaterialTheme.colorScheme.error
            )
        }
    }

    if (showDialog) {

        AlertDialog(
            onDismissRequest = {
                showDialog = false
            },
            title = {
                Text("Hapus Ternak?")
            },
            text = {
                Text("Data yang dihapus tidak dapat dikembalikan.")
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        showDialog = false
                        viewModel.hapusTernak()
                    }
                ) {
                    Text("Hapus")
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        showDialog = false
                    }
                ) {
                    Text("Batal")
                }
            }
        )
    }
}