package com.example.myapplication.features.location.data.datasource

import com.example.myapplication.core.data.key.DataKey
import com.example.myapplication.core.domain.error.DataError
import com.example.myapplication.core.domain.error.Error
import com.example.myapplication.core.domain.result.Result
import com.example.myapplication.features.location.data.local.database.Dao
import com.example.myapplication.features.location.data.mappers.toRole
import com.example.myapplication.features.location.domain.model.Role

class CacheDataSource(private val dao: Dao) : LocationDataSource() {
    override fun getLastUpdateTimestamp(dataKey: DataKey): Long {
        println("last update on " + dataKey.toString() + " in ${this::class.simpleName}")
        return 2
    }

    override fun getClientRole(): Result<Role, Error> {
        return Result.Error(DataError.SharedError.UNKNOWN)

        println("[${this::class.simpleName}] will get Client Role which update after $syncTimestamp")
        return try {
            val roleEntity = dao.getClientRole()
            Result.Success(roleEntity.toRole())
        } catch (e: Exception) {
            Result.Error(DataError.Local.UNKNOWN)
        }
    }
}
