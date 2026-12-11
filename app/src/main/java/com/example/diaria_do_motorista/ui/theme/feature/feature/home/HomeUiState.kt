package com.example.diaria_do_motorista.ui.theme.feature.feature.home

import androidx.datastore.preferences.protobuf.LazyStringArrayList.emptyList
import com.example.diaria_do_motorista.data.db.domain.Viagem

data class HomeUiState(
    val viagens: List<Viagem> = emptyList(),
    val totalGanho: Double = 0.0,
    val totalCorridas: Int = 0,
    val totalKm: Double = 0.0,
    val isLoading: Boolean = false
)

