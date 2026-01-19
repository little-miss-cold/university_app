package com.example.uniapp.ui.student.applications

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.example.uniapp.data.models.ApplicationDTO
import com.example.uniapp.network.RetrofitClient
import com.example.uniapp.repository.ApplicationRepository
import kotlinx.coroutines.launch

class StudentApplicationsViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = ApplicationRepository(RetrofitClient.getApiService(application))

    private val _applications = MutableLiveData<List<ApplicationDTO>>()
    val applications: LiveData<List<ApplicationDTO>> = _applications

    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading

    private val _error = MutableLiveData<String>()
    val error: LiveData<String> = _error

    fun loadApplications() {
        _isLoading.value = true
        viewModelScope.launch {
            val result = repository.getStudentApplications()
            result.onSuccess {
                _applications.value = it
                _error.value = ""
            }.onFailure {
                _error.value = it.message ?: "Unknown error"
            }
            _isLoading.value = false
        }
    }
}