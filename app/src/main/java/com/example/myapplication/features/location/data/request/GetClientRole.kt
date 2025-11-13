package com.example.myapplication.features.location.data.request

import com.example.myapplication.core.domain.error.Error
import com.example.myapplication.core.domain.result.Result
import com.example.myapplication.features.location.data.datasource.LocationDataSource
import com.example.myapplication.features.location.domain.model.Role

class GetClientRoleRequest() : LocationRequest<Role>() {
    override fun handleLocationRequest(dataSource: LocationDataSource): Result<Role, Error> {
        return dataSource.getClientRole()
    }
}