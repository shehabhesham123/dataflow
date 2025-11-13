package com.example.myapplication.core.data.policy

abstract class RetryPolicy(
    protected val maxAttempts: Int = MAX_ATTEMPTS,
    protected val initialDelayMs: Long = INITIAL_DELAY_MS
) {
    abstract fun shouldRetry(attempt: Int): Boolean
    abstract fun nextDelay(attempt: Int): Long

    companion object {
        const val MAX_ATTEMPTS = 3
        const val INITIAL_DELAY_MS = 1000L
    }
}