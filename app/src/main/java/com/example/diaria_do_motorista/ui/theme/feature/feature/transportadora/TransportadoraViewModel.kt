package com.example.diaria_do_motorista.ui.theme.feature.feature.transportadora

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.diaria_do_motorista.data.db.domain.Transportadora
import com.example.diaria_do_motorista.data.db.remote.dto.usuario.TransportadoraUiState
import com.example.diaria_do_motorista.data.db.repository.TransportadoraRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

@HiltViewModel
class TransportadoraViewModel @Inject constructor(
    private val repository: TransportadoraRepository
) : ViewModel()  {

    private val _uiState = MutableStateFlow(TransportadoraUiState())
    val uiState: StateFlow<TransportadoraUiState> = _uiState.asStateFlow()

    init {
        carregarTransportadoras()
    }

    fun carregarTransportadoras() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorMessage = null) }

            try {
                // 1. Busca do banco (pode ser um Flow ou suspend function, ajuste conforme seu repo)
                val listaDoBanco = repository.buscarTodas()

                // 2. Usa o Mapper que criamos na conversa anterior
                // (Se o seu repo já retorna a entidade, use o mapper. Se retorna UI, pule essa linha)
                val listaMapeada = listaDoBanco // Se tiver um modelo de UI, use: TransportadoraMappers.toUiModelList(listaDoBanco)

                _uiState.update { estado ->
                    estado.copy(
                        transportadoras = listaMapeada,
                        isLoading = false
                    )
                }
            } catch (e: Exception) {
                _uiState.update { estado ->
                    estado.copy(
                        isLoading = false,
                        errorMessage = "Erro ao carregar transportadoras: ${e.message}"
                    )
                }
            }
        }
    }

    // Função de exemplo para salvar uma nova transportadora
    fun salvarTransportadora(transportadora: Transportadora) {
        viewModelScope.launch {
            try {
                // Se o seu repositório pedir a Entidade do banco, use o mapper reverso:
                // val entidade = TransportadoraMappers.toEntity(transportadora)
                // repository.inserir(entidade)

                repository.inserir(transportadora) // Ajuste conforme seu repositório

                // Atualiza a lista após salvar
                carregarTransportadoras()
            } catch (e: Exception) {
                _uiState.update { it.copy(errorMessage = "Erro ao salvar: ${e.message}") }
            }
        }
    }
}