package com.example.ternakku.uicontroller.view

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ternakku.uicontroller.viewmodel.*

@Composable
fun HomeScreen(
    navigateToItemEntry: () -> Unit,
    navigateToItemDetail: (Int) -> Unit,
    onLogout: () -> Unit,
    viewModel: HomeViewModel = viewModel(
        factory = PenyediaViewModel.Factory
    )
) {

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(
                onClick = navigateToItemEntry
            ) {
                Text("+")
            }
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement =
                    Arrangement.SpaceBetween
            ) {
                Text(
                    "TernakKU",
                    style =
                        MaterialTheme.typography.headlineMedium
                )

                TextButton(onClick = onLogout) {
                    Text("Logout")
                }
            }

            OutlinedTextField(
                value = viewModel.keyword,
                onValueChange = viewModel::updateKeyword,
                label = { Text("Cari ternak") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            Spacer(Modifier.height(16.dp))

            when (val state = viewModel.listTernak) {

                is StatusUiTernak.Loading -> {
                    CircularProgressIndicator()
                }

                is StatusUiTernak.Error -> {

                    Text(state.message)

                    Button(
                        onClick = viewModel::loadTernak
                    ) {
                        Text("Coba Lagi")
                    }
                }

                is StatusUiTernak.Success -> {

                    val data = viewModel.hasilPencarian(
                        state.ternak
                    )

                    if (data.isEmpty()) {
                        Text("Data ternak tidak ditemukan")
                    }

                    LazyColumn(
                        verticalArrangement =
                            Arrangement.spacedBy(8.dp)
                    ) {
                        items(
                            items = data,
                            key = { it.id }
                        ) { ternak ->

                            Card(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable {
                                        navigateToItemDetail(
                                            ternak.id
                                        )
                                    }
                            ) {
                                Column(
                                    modifier =
                                        Modifier.padding(16.dp)
                                ) {
                                    Text(ternak.nama)
                                    Text(ternak.jenis)
                                    Text(
                                        "${ternak.jumlah} ekor"
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}