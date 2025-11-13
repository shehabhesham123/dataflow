package com.example.myapplication.core.domain.error

interface Error

sealed interface DataError : Error {
    enum class SharedError: DataError{
        NOT_ALLOWED,
        UNKNOWN
    }

    enum class Remote : DataError {
        REQUEST_TIMEOUT,
        TOO_MANY_REQUESTS,
        NO_INTERNET,
        SERVER,
        SERIALIZATION,
        UNKNOWN
    }

    enum class Local : DataError {
        DISK_FULL,
        UNKNOWN
    }

    enum class Preference : DataError {
        UNKNOWN
    }
}