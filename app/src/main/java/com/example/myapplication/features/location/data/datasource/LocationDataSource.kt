package com.example.myapplication.features.location.data.datasource

import com.example.myapplication.core.data.datasource.DataSource
import com.example.myapplication.core.domain.error.Error
import com.example.myapplication.core.domain.result.Result
import com.example.myapplication.features.location.domain.model.Role

abstract class LocationDataSource : DataSource() {
    abstract fun getClientRole(): Result<Role, Error>
}