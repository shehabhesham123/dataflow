package com.example.myapplication.core.domain.result

import com.example.myapplication.core.domain.error.Error

sealed class Result<out D, out E : Error> {

    data class Success<out D>(val data: D) : Result<D, Nothing>()
    data class Error<out E : com.example.myapplication.core.domain.error.Error>(val error: E) :
        Result<Nothing, E>()

    var isSuccess = this is Success
        private set
    var isError = this is Result.Error
        private set

    fun <T> fold(onSuccess: (D) -> T, onFailure: (E) -> T): T =
        when (this) {
            is Success -> onSuccess(data)
            is Result.Error -> onFailure(error)
        }

    suspend fun <T> coFold(onSuccess: suspend (D) -> T, onFailure: suspend (E) -> T): T =
        when (this) {
            is Success -> onSuccess(data)
            is Result.Error -> onFailure(error)
        }
}
