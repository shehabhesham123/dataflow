package com.example.myapplication.features.location.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.core.domain.error.Error
import com.example.myapplication.features.location.domain.model.Role
import com.example.myapplication.features.location.domain.repo.LocationRepo
import kotlinx.coroutines.launch

class LocationViewmodel(private val repo: LocationRepo) : ViewModel() {

    fun getRole() {
        viewModelScope.launch {
            repo.getRole().collect {
                it.fold(::onSuccess, ::onFailure)

            }
        }
    }

    private fun onSuccess(data: Role){
        println("Collect new data : "+data)
    }
    private fun onFailure(error: Error){
        println("failure to get data ")
    }
}