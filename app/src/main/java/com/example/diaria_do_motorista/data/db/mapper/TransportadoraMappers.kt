package com.example.diaria_do_motorista.data.db.mapper

import com.example.diaria_do_motorista.data.db.domain.Transportadora

object TransportadoraMappers {
    /**
     * Trata os dados que vêm do banco, garantindo que não haja "nulls" na tela.
     */
    fun formatarParaTela(transportadora: Transportadora): Transportadora {
        return transportadora.copy(
            nome = transportadora.nome?.trim() ?: "Não informado",
            cnpj = transportadora.cnpj?.trim() ?: "Não informado",
            telefone = transportadora.telefone?.trim() ?: "Não informado"
        )
    }
}

    /***CONVERTE A ENTIDADE DO BANCO DE DADOS PARA O MODELO USADO NA TELA*/
    fun toUiModel(Transportadora: Transportadora):TransportadoraUi{
        return TransportadoraUi(
            id = transportadora.id,
            nome = transportadora.nome ?: "Sem nome",
            cnpj = transportadora.cnpj ?: "",
            telefone = transportadora.telefone ?: "",
            email = transportadora.email ?: "",
            endereco = transportadora.endereco ?: "",
            ativo = transportadora.ativo

        )
    }
    /***CONVERTE O MODELO USADO NA TELA PARA A ENTIDADE DO BANCO DE DADOS*/
fun toEntity(Transportadora: TransportadoraUi): Transportadora{
    return Transportadora(
        id = transportadora.id,
        nome = uiModel.nome,
        cnpj = uiModel.cnpj,
        telefone = uiModel.telefone,
        email = uiModel.email,
        endereco = uiModel.endereco,
        ativo = uiModel.ativo
    )
}
    /**
     * Converte uma lista inteira de uma vez só (Muito útil ao buscar do banco).
     */
    fun toUiModelList(transportadoras: List<Transportadora>): List<TransportadoraUi> {
        return transportadoras.map { toUiModel(it) }
    }
}


