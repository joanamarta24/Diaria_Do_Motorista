package com.example.diaria_do_motorista.ui.theme.feature.feature.transportadora

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.diaria_do_motorista.data.db.remote.dto.usuario.TransportadoraUiState

@Composable
fun TransportadoraRoute(
    viewModel: TransportadoraViewModel = viewModel(),
    onVoltar: () -> Unit
){
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    TransportadoraScreen(
        uiState = uiState,
        onRecarregar = {viewModel.carregarTransportadoras()}
    )
}
@Composable
fun TransportadoraScreen(
    uiState: TransportadoraUiState,
    onRecarregar: () -> Unit
){
    Box(modifier = Modifier.fillMaxSize().padding(16.dp)){
        if(uiState.isLoading){

        }
    }
}