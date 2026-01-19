package com.example.uniapp.ui.student.profile

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.example.uniapp.data.models.StudentProfileDTO
import com.example.uniapp.network.RetrofitClient
import com.example.uniapp.repository.StudentRepository
import kotlinx.coroutines.launch

class StudentProfileViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = StudentRepository(RetrofitClient.getApiService(application))

    private val _profile = MutableLiveData<StudentProfileDTO>()
    val profile: LiveData<StudentProfileDTO> = _profile

    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading

    private val _error = MutableLiveData<String>()
    val error: LiveData<String> = _error

    fun loadProfile() {
        _isLoading.value = true
        viewModelScope.launch {
            val result = repository.getProfile()
            result.onSuccess {
                _profile.value = it
                _error.value = ""
            }.onFailure {
                _error.value = it.message ?: "Unknown error"
            }
            _isLoading.value = false
        }
    }

    fun updateProfile(profile: StudentProfileDTO) {
        _isLoading.value = true
        viewModelScope.launch {
            val result = repository.updateProfile(profile)
            result.onSuccess {
                _profile.value = it
                _error.value = ""
            }.onFailure {
                _error.value = it.message ?: "Unknown error"
            }
            _isLoading.value = false
        }
    }

    fun deleteProfile() {
        _isLoading.value = true
        viewModelScope.launch {
            val result = repository.deleteProfile()
            result.onSuccess {
                _profile.value = StudentProfileDTO()
                _error.value = ""
            }.onFailure {
                _error.value = it.message ?: "Unknown error"
            }
            _isLoading.value = false
        }
    }
}