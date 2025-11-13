package com.example.myapplication.features.location.domain.repo

import com.example.myapplication.core.domain.error.Error
import com.example.myapplication.core.domain.result.Result
import com.example.myapplication.features.location.domain.model.Role
import kotlinx.coroutines.flow.Flow

interface LocationRepo {
    fun getRole(): Flow<Result<Role, Error>>
}