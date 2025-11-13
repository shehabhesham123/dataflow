package com.example.myapplication.features.location.data.handler

import com.example.myapplication.core.data.policy.RetryPolicy
import com.example.myapplication.features.location.data.datasource.LocationDataSource

class CacheHandler(
    successor: LocationHandler?,
    dataSource: LocationDataSource,
    retryPolicy: RetryPolicy
) : LocationHandler(successor, dataSource, retryPolicy) {
}