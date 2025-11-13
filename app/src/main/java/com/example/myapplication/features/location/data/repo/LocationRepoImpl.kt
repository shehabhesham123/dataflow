package com.example.myapplication.features.location.data.repo

import com.example.myapplication.core.data.handler.Handler
import com.example.myapplication.core.data.handler.HandlerContext
import com.example.myapplication.core.domain.error.DataError
import com.example.myapplication.core.domain.error.Error
import com.example.myapplication.core.domain.result.Result
import com.example.myapplication.features.location.data.key.LocationDataKey
import com.example.myapplication.features.location.data.request.GetClientRoleRequest
import com.example.myapplication.features.location.domain.model.Role
import com.example.myapplication.features.location.domain.repo.LocationRepo
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow

class LocationRepoImpl(private val firstChain: Handler) : LocationRepo {
    override fun getRole(): Flow<Result<Role, Error>> = callbackFlow {
        val isHandled = firstChain.handle(
            request = GetClientRoleRequest(),
            context = HandlerContext(
                onSuccess = { data ->
                    println("✅ [OnSuccess] Received data: $data ")
                    trySend(Result.Success(data))
                },
                onReceiveSuccessorData = { freshData, dataSource ->
                    println(
                        "🔄 [Successor] Fresh data received: $freshData from successor. " +
                                "Syncing to current data source using ${dataSource::class.simpleName} "
                    )
                },
                dataKey = LocationDataKey.Role
            )
        )
        if (!isHandled) trySend(Result.Error(DataError.SharedError.UNKNOWN))

        awaitClose {}
    }

}