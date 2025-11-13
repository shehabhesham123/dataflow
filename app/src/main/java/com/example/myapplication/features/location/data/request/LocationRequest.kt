package com.example.myapplication.features.location.data.request

import com.example.myapplication.core.data.datasource.DataSource
import com.example.myapplication.core.data.request.Request
import com.example.myapplication.core.domain.error.DataError
import com.example.myapplication.core.domain.error.Error
import com.example.myapplication.core.domain.result.Result
import com.example.myapplication.features.location.data.datasource.LocationDataSource

open class LocationRequest<T>() : Request<T>() {
    override fun handle(dataSource: DataSource): Result<T, Error> {
        return try {
            handleLocationRequest(dataSource as LocationDataSource)
        } catch (e: Exception) {
            println(e.stackTrace)
            Result.Error(DataError.SharedError.UNKNOWN)
        }
    }

    open fun handleLocationRequest(dataSource: LocationDataSource): Result<T, Error> {
        throw Exception("You must override handleLocationRequest function if you want extends from LocationRequest")
    }
}