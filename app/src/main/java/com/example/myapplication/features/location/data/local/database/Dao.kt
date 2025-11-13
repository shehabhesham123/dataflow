package com.example.myapplication.features.location.data.local.database

import com.example.myapplication.features.location.data.local.entity.RoleEntity

object Dao {
    fun getClientRole(): RoleEntity {
        return RoleEntity("RoleEntity")
    }
}