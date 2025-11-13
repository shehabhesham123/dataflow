package com.example.myapplication.features.location.data.remote

import com.example.myapplication.features.location.data.remote.dto.RoleDto

object ApiService {
    fun getClientRole(): RoleDto{
        return RoleDto("RoleDto")
    }
}