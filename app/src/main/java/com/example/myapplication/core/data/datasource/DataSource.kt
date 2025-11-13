package com.example.myapplication.core.data.datasource

import com.example.myapplication.core.data.key.DataKey

abstract class DataSource {
    protected var syncTimestamp: Long = 0
    abstract fun getLastUpdateTimestamp(dataKey: DataKey): Long
    fun updateLastUpdateTimestamp(timestamp: Long) {
        this.syncTimestamp = timestamp
    }
}