package com.example.myapplication.features.location.data.handler

import com.example.myapplication.core.data.handler.Handler
import com.example.myapplication.core.data.policy.RetryPolicy
import com.example.myapplication.features.location.data.datasource.LocationDataSource

abstract class LocationHandler(
    successor: LocationHandler?,
    dataSource: LocationDataSource,
    retryPolicy: RetryPolicy
) :
    Handler(successor, dataSource, retryPolicy) {
}