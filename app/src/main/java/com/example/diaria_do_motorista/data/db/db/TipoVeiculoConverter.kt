package com.example.diaria_do_motorista.data.db.db

import androidx.room.TypeConverter
import com.example.diaria_do_motorista.data.db.remote.enums.TipoVeiculo

class TipoVeiculoConverter {
    @TypeConverter
    fun fromTipoVeiculo(tipo: TipoVeiculo?): String? {
        return tipo?.name
    }
    @TypeConverter
    fun toTipoVeiculo(tipo: String?): TipoVeiculo? {
        return when (tipo) {
            "CARRO" -> TipoVeiculo.CARRO
            "MOTO" -> TipoVeiculo.MOTO
            "CAMINHAO" -> TipoVeiculo.CAMINHAO
            "VAN" -> TipoVeiculo.VAN
            "ONIBUS" -> TipoVeiculo.ONIBUS
            else -> null
        }
    }
}