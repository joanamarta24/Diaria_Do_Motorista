package com.example.diaria_do_motorista.data.db.mapper

import com.example.diaria_do_motorista.data.db.domain.Diaria
import com.example.diaria_do_motorista.data.db.domain.Viagem

// Converte do Banco de Dados para a Tela
fun Diaria.toViagem(): Viagem {
    return Viagem(
        id = this.id.toString(), // Correção do this e da sintaxe
        descricao = this.descricao,
        valor = this.valor,
        km = this.km
    )
}

// Converte da Tela para o Banco de Dados (Útil ao salvar)
fun Viagem.toDiaria(usuarioId: Int): Diaria {
    return Diaria(
        id = this.id.toIntOrNull() ?: 0,
        usuarioId = usuarioId,
        descricao = this.descricao,
        valor = this.valor,
        km = this.km
    )
}