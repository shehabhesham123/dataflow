package com.example.myapplication.core.data.request

import com.example.myapplication.core.data.datasource.DataSource
import com.example.myapplication.core.domain.error.Error
import com.example.myapplication.core.domain.result.Result

abstract class Request<T>() {
    abstract fun handle(dataSource: DataSource): Result<T, Error>
}