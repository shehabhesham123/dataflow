package com.example.myapplication.features.location.data.datasource

import com.example.myapplication.core.data.key.DataKey
import com.example.myapplication.core.domain.error.DataError
import com.example.myapplication.core.domain.error.Error
import com.example.myapplication.core.domain.result.Result
import com.example.myapplication.features.location.data.local.preference.SharedPreference
import com.example.myapplication.features.location.domain.model.Role

class PreferenceDataSource(private val sharedPreference: SharedPreference) : LocationDataSource() {
    override fun getLastUpdateTimestamp(dataKey: DataKey): Long {
        println("last update on " + dataKey.toString() + " in ${this::class.simpleName}")
        return 1
    }

    override fun getClientRole(): Result<Role, Error> {
        return Result.Error(DataError.SharedError.UNKNOWN)

        println("[${this::class.simpleName}] will get Client Role which update after $syncTimestamp")
        return Result.Error(DataError.SharedError.NOT_ALLOWED)
    }
}