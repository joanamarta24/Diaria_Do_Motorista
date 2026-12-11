package com.example.diaria_do_motorista.ui.theme.feature.feature.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.diaria_do_motorista.data.db.domain.Viagem
import com.example.diaria_do_motorista.data.db.mapper.toViagem
import com.example.diaria_do_motorista.data.db.mapper.toDiaria
import com.example.diaria_do_motorista.data.db.repository.DiariaRepository
import com.example.diaria_do_motorista.data.db.repository.UsuarioRepository
import com.example.diaria_do_motorista.data.db.session.AuthStateViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class HomeViewModel (
    private val diariaRepository: DiariaRepository,
    private val usuarioRepository: UsuarioRepository,
    private val authStateViewModel: AuthStateViewModel
): ViewModel() {

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    init {
        carregarViagens()
    }

    /**
     * Carrega as diárias do usuário logado.
     * Usa o collect para escutar mudanças no banco em tempo real.
     */
    fun carregarViagens() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }

            // Pega o usuário logado
            val usuario = authStateViewModel.usuarioAtual
            if (usuario == null) {
                _uiState.update { it.copy(isLoading = false) }
                return@launch
            }

            // Supondo que o repositório retorne um Flow<List<Diaria>>
            diariaRepository.buscarPorUsuario(usuario.id).collect { diarias ->
                val viagensMapeadas = diarias.map { it.toViagem() }

                _uiState.update { estado ->
                    estado.copy(
                        viagens = viagensMapeadas,
                        totalGanho = viagensMapeadas.sumOf { it.valor },
                        totalCorridas = viagensMapeadas.size,
                        totalKm = viagensMapeadas.sumOf { it.km },
                        isLoading = false
                    )
                }
            }
        }
    }

    /**
     * Adiciona uma nova viagem.
     * Não precisa atualizar a lista na mão aqui, pois o 'collect' lá em cima vai
     * perceber a mudança no banco e atualizar a tela automaticamente.
     */
    fun adicionarViagem(viagem: Viagem) {
        viewModelScope.launch {
            val usuario = authStateViewModel.usuarioAtual ?: return@launch

            // Usa o mapper para salvar no banco
            val diaria = viagem.toDiaria(usuarioId = usuario.id)
            diariaRepository.inserir(diaria)
        }
    }

    /**
     * Remove uma viagem. (Criei essa função, pois você tentou misturar ela no adicionar)
     */
    fun removerViagem(viagemId: String) {
        viewModelScope.launch {
            // Converte o ID. Se o seu banco usar Long, troque para toLongOrNull()
            val idNumerico = viagemId.toIntOrNull() ?: return@launch
            diariaRepository.deletarPorId(idNumerico)
            // O collect cuidará de atualizar a lista e os totais
        }
    }

    /**
     * Faz logout do usuário e limpa o estado da tela.
     */
    fun logout() {
        viewModelScope.launch {
            authStateViewModel.logout()
            _uiState.value = HomeUiState()
        }
    }
}