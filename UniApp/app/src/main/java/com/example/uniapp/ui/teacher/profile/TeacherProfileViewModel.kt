package com.example.uniapp.ui.teacher.profile

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.example.uniapp.data.models.TeacherProfileDTO
import com.example.uniapp.network.RetrofitClient
import com.example.uniapp.repository.TeacherRepository
import kotlinx.coroutines.launch

class TeacherProfileViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = TeacherRepository(RetrofitClient.getApiService(application))

    private val _profile = MutableLiveData<TeacherProfileDTO>()
    val profile: LiveData<TeacherProfileDTO> = _profile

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

    fun updateProfile(profile: TeacherProfileDTO) {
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
                _profile.value = TeacherProfileDTO()
                _error.value = ""
            }.onFailure {
                _error.value = it.message ?: "Unknown error"
            }
            _isLoading.value = false
        }
    }
}