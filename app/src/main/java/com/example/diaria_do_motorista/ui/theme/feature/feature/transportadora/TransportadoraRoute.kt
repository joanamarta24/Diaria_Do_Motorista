package com.example.diaria_do_motorista.ui.theme.feature.feature.transportadora

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyItemScope
import androidx.compose.foundation.lazy.items // IMPORTANTE: Faltava este import
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.diaria_do_motorista.data.db.remote.dto.usuario.TransportadoraUiState
@Composable
fun TransportadoraRoute(
    viewModel: TransportadoraViewModel = viewModel(), // Se usar Hilt, troque para hiltViewModel()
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
            CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
        }else if (uiState.errorMessage != null){
            //CENTRALIZAR O ERRO
            Box(modifier = Modifier.align(Alignment.Center)){
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally
                ){
                    Text(
                        text = uiState.errorMessage,
                        color = MaterialTheme.colorScheme.error
                    )
                    Button(onClick = onRecarregar, modifier = Modifier.padding(top = 8.dp)) {
                        Text("Tentar novamente")
                    }
                }
            }
        } else {
            LazyColumn(modifier = Modifier.fillMaxSize()) {
                items(uiState.transportadoras) { transportadora ->
                    Text(
                        text = transportadora.nome,
                        style = MaterialTheme.typography.bodyLarge,
                        modifier = Modifier.padding(vertical = 8.dp)
                    )
                }
            }
        }
    }
}

