package com.example.uniapp.ui.student.search

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.example.uniapp.data.models.TeacherProfileDTO
import com.example.uniapp.network.RetrofitClient
import com.example.uniapp.repository.SearchRepository
import com.example.uniapp.repository.ApplicationRepository
import com.example.uniapp.data.models.ApplicationDTO
import kotlinx.coroutines.launch

class SearchViewModel(application: Application) : AndroidViewModel(application) {
    private val searchRepository = SearchRepository(RetrofitClient.getApiService(application))
    private val applicationRepository = ApplicationRepository(RetrofitClient.getApiService(application))

    private val _teachers = MutableLiveData<List<TeacherProfileDTO>>()
    val teachers: LiveData<List<TeacherProfileDTO>> = _teachers

    private val _selectedTeacher = MutableLiveData<TeacherProfileDTO>()
    val selectedTeacher: LiveData<TeacherProfileDTO> = _selectedTeacher

    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading

    private val _error = MutableLiveData<String>()
    val error: LiveData<String> = _error

    private val _applicationSuccess = MutableLiveData<Boolean>()
    val applicationSuccess: LiveData<Boolean> = _applicationSuccess

    fun loadTeachers() {
        _isLoading.value = true
        viewModelScope.launch {
            val result = searchRepository.searchTeachers()
            result.onSuccess {
                _teachers.value = it
                _error.value = ""
            }.onFailure {
                _error.value = it.message ?: "Unknown error"
            }
            _isLoading.value = false
        }
    }

    fun getTeacherDetail(userId: Long) {
        _isLoading.value = true
        viewModelScope.launch {
            val result = searchRepository.getTeacherProfile(userId)
            result.onSuccess {
                _selectedTeacher.value = it
                _error.value = ""
            }.onFailure {
                _error.value = it.message ?: "Unknown error"
            }
            _isLoading.value = false
        }
    }

    fun applyToTeacher(teacherId: Long, comment: String?) {
        _isLoading.value = true
        viewModelScope.launch {
            val result = applicationRepository.submitApplication(teacherId, comment)
            result.onSuccess {
                _applicationSuccess.value = true
                _error.value = ""
            }.onFailure {
                _error.value = it.message ?: "Unknown error"
                _applicationSuccess.value = false
            }
            _isLoading.value = false
        }
    }
}