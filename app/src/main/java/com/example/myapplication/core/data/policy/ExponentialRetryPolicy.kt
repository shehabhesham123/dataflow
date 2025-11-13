package com.example.myapplication.core.data.policy

import kotlin.math.pow

class ExponentialRetryPolicy(
    maxAttempts: Int = MAX_ATTEMPTS,
    initialDelayMs: Long = INITIAL_DELAY_MS
) : RetryPolicy(maxAttempts, initialDelayMs) {
    override fun shouldRetry(attempt: Int): Boolean {
        return attempt < maxAttempts
    }

    override fun nextDelay(attempt: Int): Long {
        return initialDelayMs * (2.0.pow(attempt - 1)).toLong()
    }
}