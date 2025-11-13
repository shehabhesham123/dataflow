package com.example.myapplication.core.data.handler

import com.example.myapplication.core.data.datasource.DataSource
import com.example.myapplication.core.data.key.DataKey

data class HandlerContext<T>(
    val onSuccess: (T) -> Unit,
    val onReceiveSuccessorData: (T, DataSource) -> Unit,
    val dataKey: DataKey,
)