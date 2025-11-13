package com.example.myapplication.features.location.data.datasource

import com.example.myapplication.core.data.key.DataKey
import com.example.myapplication.core.domain.error.DataError
import com.example.myapplication.core.domain.error.Error
import com.example.myapplication.core.domain.result.Result
import com.example.myapplication.features.location.data.mappers.toRole
import com.example.myapplication.features.location.data.remote.ApiService
import com.example.myapplication.features.location.domain.model.Role

class RemoteDataSource(private val apiService: ApiService) : LocationDataSource() {
    override fun getLastUpdateTimestamp(dataKey: DataKey): Long {
        println("last update on " + dataKey.toString() + " in ${this::class.simpleName}")
        return 3
    }

    override fun getClientRole(): Result<Role, Error> {
        println("[${this::class.simpleName}] will get Client Role which update after $syncTimestamp")
        return Result.Error(DataError.SharedError.UNKNOWN)
        // should call safeCall function
        return try {
            val roleDto = apiService.getClientRole()
            Result.Success(roleDto.toRole())
        } catch (e: Exception) {
            Result.Error(DataError.Remote.SERVER)
        }
    }
}