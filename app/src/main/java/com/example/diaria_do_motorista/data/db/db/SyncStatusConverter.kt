package com.example.diaria_do_motorista.data.db.converter

import androidx.room.TypeConverter
import com.example.diaria_do_motorista.data.db.remote.enums.status.SyncStatus

class SyncStatusConverter {

    @TypeConverter
    fun fromSyncStatus(status: SyncStatus?): Int? {
        return status?.ordinal
    }

    @TypeConverter
    fun toSyncStatus(status: Int?): SyncStatus? {
        return when (status) {
            0 -> SyncStatus.PENDING
            1 -> SyncStatus.SYNCED
            2 -> SyncStatus.ERROR
            3 -> SyncStatus.IN_PROGRESS
            else -> null
        }
    }
}