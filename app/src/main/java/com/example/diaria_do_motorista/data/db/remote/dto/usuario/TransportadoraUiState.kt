package com.example.diaria_do_motorista.data.db.remote.dto.usuario

import androidx.datastore.preferences.protobuf.LazyStringArrayList

data class TransportadoraUiState(
    val isLoading: Boolean = false,
    val transportadoras: List<TransportadoraUi> = LazyStringArrayList.emptyList(),
    val errorMessage: String? = null
)