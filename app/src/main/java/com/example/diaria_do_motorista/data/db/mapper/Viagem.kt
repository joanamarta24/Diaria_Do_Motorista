package com.example.diaria_do_motorista.data.db.mapper

import com.example.diaria_do_motorista.data.db.domain.Diaria
import com.example.diaria_do_motorista.data.db.domain.Viagem

fun Diaria.toViagem(): Viagem = Viagem(
    id = this.id, // Sem .toString()
    descricao = this.descricao,
    valor = this.valor,
    km = this.km
)

fun Viagem.toDiaria(usuarioId: Int): Diaria = Diaria(
    id = this.id, // Sem .toIntOrNull() ?: 0. Se for 0, o Room cria novo.
    usuarioId = usuarioId,
    descricao = this.descricao,
    valor = this.valor,
    km = this.km
)