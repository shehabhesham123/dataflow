package com.example.myapplication.core.data.handler

import com.example.myapplication.core.data.datasource.DataSource
import com.example.myapplication.core.data.key.DataKey
import com.example.myapplication.core.data.policy.RetryPolicy
import com.example.myapplication.core.data.policy.RetryPolicy.Companion.MAX_ATTEMPTS
import com.example.myapplication.core.data.request.Request
import com.example.myapplication.core.domain.error.DataError
import com.example.myapplication.core.domain.error.Error
import com.example.myapplication.core.domain.result.Result
import com.example.myapplication.core.presentation.ConsoleLogger
import kotlinx.coroutines.delay


abstract class Handler(
    protected val successor: Handler?,
    protected val dataSource: DataSource,
    protected val retryPolicy: RetryPolicy
) {
    suspend fun <T> handle(
        request: Request<T>,
        context: HandlerContext<T>,
    ): Boolean {
        ConsoleLogger.info("🔹 [${this::class.simpleName}] Handling request on ${dataSource::class.simpleName}")

        val localResult = tryHandleWithRetry(request = request) { it.handle(dataSource) }
        localResult?.fold(
            onSuccess = { data ->
                context.onSuccess(data)
                ConsoleLogger.info("✅ Local data retrieved from ${dataSource::class.simpleName}")
            },
            onFailure = { error ->
                ConsoleLogger.error("❌ Local data failed on ${dataSource::class.simpleName}: $error")
            }
        )
        val handledLocally = (localResult != null)
        val handledBySuccessor = successorHandling(request, context)

        return (handledLocally || handledBySuccessor)
    }

    private suspend fun <T> tryHandleWithRetry(
        request: Request<T>,
        initialDelayMs: Long = 1000L,
        executeRequest: (Request<T>) -> Result<T, Error>,
    ): Result<T, Error>? {
        var attempt = 0
        while (true) {
            attempt++
            ConsoleLogger.info("🔸 Attempt $attempt/$MAX_ATTEMPTS on ${dataSource::class.simpleName}")

            val result = executeRequest(request)
            when (result) {
                is Result.Success -> {
                    ConsoleLogger.info("✅ Attempt $attempt succeeded on ${dataSource::class.simpleName}")
                    return result
                }

                is Result.Error -> {
                    ConsoleLogger.error("❌ Attempt $attempt failed on ${dataSource::class.simpleName}: ${result.error}")
                    if (result.error == DataError.SharedError.NOT_ALLOWED) {
                        ConsoleLogger.warn("⚠️ NOT_ALLOWED error detected. Stopping retries on ${dataSource::class.simpleName}")
                        return null
                    }
                }
            }
            if (retryPolicy.shouldRetry(attempt = attempt)) {
                val delayMs = retryPolicy.nextDelay(attempt = attempt)
                ConsoleLogger.info("⏳ Retrying after ${delayMs}ms...")
                delay(delayMs)
            } else {
                ConsoleLogger.warn("⚠️ All $MAX_ATTEMPTS attempts failed.")
                return null
            }
        }
    }

    private suspend fun <T> successorHandling(
        request: Request<T>,
        context: HandlerContext<T>,
    ): Boolean {
        if (successor != null) {
            ConsoleLogger.info("🔹 Passing request to successor: ${successor::class.simpleName}")

            setSuccessorSyncTimestamp(dataKey = context.dataKey)

            return successor.handle(
                request = request,
                context = context.copy(
                    onSuccess = {
                        context.onSuccess(it)
                        context.onReceiveSuccessorData(it, dataSource) // sync fresh data
                    },
                )
            )
        } else {
            ConsoleLogger.info("🚫 No successor for ${this::class.simpleName}")
        }
        return false
    }

    private fun setSuccessorSyncTimestamp(dataKey: DataKey) {
        val timestamp = dataSource.getLastUpdateTimestamp(dataKey = dataKey)
        successor?.dataSource?.updateLastUpdateTimestamp(timestamp)
        if (successor != null)
            ConsoleLogger.info("⏱ Synced timestamp from ${dataSource::class.simpleName} → ${successor.dataSource::class.simpleName}")
    }

}