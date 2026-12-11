package com.example.diaria_do_motorista.data.db.db

import androidx.room.TypeConverter
import com.example.diaria_do_motorista.data.db.remote.enums.TipoUsuario

class TipoUsuarioConverter {
    @TypeConverter
    fun fromTipoUsuario(tipo: TipoUsuario?): String? {
        return tipo?.name
    }
   @TypeConverter
   fun toTipoUsuario(value: String?): TipoUsuario? {
       return when (tipo){
           "ADMIN" -> TipoUsuario.ADMIN
           "MOTORISTA" -> TipoUsuario.MOTORISTA
           "GERENTE" -> TipoUsuario.GERENTE
           else -> null
       }
   }
}