package com.example.myapplication.features.location.data.mappers

import com.example.myapplication.features.location.data.local.entity.RoleEntity
import com.example.myapplication.features.location.data.remote.dto.RoleDto
import com.example.myapplication.features.location.domain.model.Role

fun RoleEntity.toRole() = Role(this.role)
fun RoleDto.toRole() = Role(this.role)
