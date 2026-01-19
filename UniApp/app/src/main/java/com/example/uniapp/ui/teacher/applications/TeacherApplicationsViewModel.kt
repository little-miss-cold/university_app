package com.example.uniapp.ui.teacher.applications

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.example.uniapp.data.models.ApplicationDTO
import com.example.uniapp.data.models.StudentProfileDTO
import com.example.uniapp.network.RetrofitClient
import com.example.uniapp.repository.ApplicationRepository
import kotlinx.coroutines.launch

class TeacherApplicationsViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = ApplicationRepository(RetrofitClient.getApiService(application))

    private val _studentProfile = MutableLiveData<StudentProfileDTO>()
    val studentProfile: LiveData<StudentProfileDTO> get() = _studentProfile

    private val _selectedApplication = MutableLiveData<ApplicationDTO>()
    val selectedApplication: LiveData<ApplicationDTO> get() = _selectedApplication

    private val _applications = MutableLiveData<List<ApplicationDTO>>()
    val applications: LiveData<List<ApplicationDTO>> = _applications

    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading

    private val _error = MutableLiveData<String>()
    val error: LiveData<String> = _error

    private var selectedApplicationId: Long? = null

    fun loadApplications() {
        _isLoading.value = true
        viewModelScope.launch {
            val result = repository.getTeacherApplications()
            result.onSuccess {
                _applications.value = it
                selectedApplicationId?.let { id ->
                    it.firstOrNull { app -> app.applicationId == id }?.let { app ->
                        _selectedApplication.value = app
                    }
                }
                _error.value = ""
            }.onFailure {
                _error.value = it.message ?: "Unknown error"
            }
            _isLoading.value = false
        }
    }

    fun loadApplication(applicationId: Long) {
        selectedApplicationId = applicationId
        val app = _applications.value?.firstOrNull { it.applicationId == applicationId }
        if (app != null) {
            _selectedApplication.value = app
        }
    }

    fun loadStudentProfile(studentId: Long) {
        viewModelScope.launch {
            try {
                _isLoading.value = true
                val resp = repository.getStudentProfile(studentId)
                if (resp.isSuccessful) {
                    _studentProfile.value = resp.body()
                } else {
                    _error.value = "Failed to load student profile"
                }
            } catch (e: Exception) {
                _error.value = e.message
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun updateApplicationStatus(applicationId: Long, newStatus: String) {
        viewModelScope.launch {
            val result = repository.updateApplicationStatus(applicationId, newStatus)
            result.onSuccess {
                loadApplications()
            }.onFailure {
                _error.value = it.message ?: "Unknown error"
            }
        }
    }
}
