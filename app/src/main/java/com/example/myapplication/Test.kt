/*
package com.example.myapplication

class Repo {
    val remoteHandler = RemoteHandler(null, RemoteDataSource())
    val cacheHandler = CacheHandler(remoteHandler, CacheDataSource())
    val preferenceHandler = PreferenceHandler(cacheHandler, PreferenceDataSource())
    fun getClient(onSuccess: (String) -> Unit) {
        preferenceHandler.handle(
            GetClientRequest(0),
            onSuccess = {
                onSuccess(it)
                println("res " + it)
            }, onReceiveSuccessorData = { data, dataSource ->
                println("i will use ${dataSource::class.simpleName} to insert data :${data}")
            }, onFailure = {
                println("Error")
            }, timestamp = {
                it.getLastUpdateOnTable("Client")
            })
    }

}

abstract class Handler(val successor: Handler?, val dataSource: DataSource) {
    fun <T> handle(
        request: Request<T>,
        onSuccess: (T) -> Unit,
        onFailure: (String) -> Unit,
        onReceiveSuccessorData: (T, DataSource) -> Unit,
        timestamp: (DataSource) -> Long
    ) {
        var attempts = 2
        var success = false
        while (attempts > 0 && !success) {
            try {
                var res = request.handle(dataSource)
                if (res is Either.Left) {
                    onSuccess(res.left)
                    success = true
                }else{
                    attempts--
                }
            } catch (e: Exception) {
                attempts--
            }
        }
        request.timestamp = timestamp(dataSource)
        successor?.handle(
            request,
            {
                onSuccess(it)
                onReceiveSuccessorData(it, dataSource)
            },
            onFailure, onReceiveSuccessorData, timestamp
        )

        if (successor == null && !success) onFailure("Error")
    }
}

class PreferenceHandler(successor: Handler?, dataSource: DataSource) : Handler(successor, dataSource) {}
class CacheHandler(successor: Handler?, dataSource: DataSource) : Handler(successor, dataSource) {}
class RemoteHandler(successor: Handler?, dataSource: DataSource) : Handler(successor, dataSource) {}

abstract class Request<T>(var timestamp: Long) {
    abstract fun handle(dataSource: DataSource): Either<T, Error>
}

class GetClientRequest(timestamp: Long) : Request<String>(timestamp) {
    override fun handle(dataSource: DataSource): Either<String, Error> {
        val client = dataSource.getClient(timestamp)
        println("i will get client from ${dataSource::class.simpleName}")
        return client
    }
}

class ActionNotAllowed : Exception()

interface DataSource {
    fun getLastUpdateOnTable(tableName: String): Long   // timestamp
    fun getClient(timestamp: Long): Either<String, Error>
}

class PreferenceDataSource() : DataSource {
    override fun getLastUpdateOnTable(tableName: String): Long {
        return 12
    }

    override fun getClient(timestamp: Long): Either<String, Error> {
        println("Preference timestamp: ${timestamp}")
        return Either.Right(DataError.Local.UNKNOWN)
    }
}

class CacheDataSource() : DataSource {
    override fun getLastUpdateOnTable(tableName: String): Long {
        return 13
    }

    override fun getClient(timestamp: Long): Either<String, Error> {
        println("Cache timestamp: ${timestamp}")
        return Either.Right(DataError.Local.UNKNOWN)
    }
}

class RemoteDataSource() : DataSource {
    override fun getLastUpdateOnTable(tableName: String): Long {
        return 14
    }

    override fun getClient(timestamp: Long): Either<String, Error> {
        println("Remote timestamp: ${timestamp}")

        println("I will get client from remote")
        return Either.Left("Remote Client")
    }
}

interface Error

sealed interface DataError : Error {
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
}


*/
