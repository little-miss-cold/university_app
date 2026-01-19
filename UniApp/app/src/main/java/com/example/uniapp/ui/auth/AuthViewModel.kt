package com.example.uniapp.ui.auth

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.example.uniapp.data.models.JwtResponse
import com.example.uniapp.network.RetrofitClient
import com.example.uniapp.repository.AuthRepository
import kotlinx.coroutines.launch

class AuthViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = AuthRepository(
        RetrofitClient.getApiService(application),
        application
    )

    private val _signupResult = MutableLiveData<Result<String>>()
    val signupResult: LiveData<Result<String>> = _signupResult

    private val _loginResult = MutableLiveData<Result<JwtResponse>>()
    val loginResult: LiveData<Result<JwtResponse>> = _loginResult

    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading

    fun signup(email: String, password: String, userType: String) {
        _isLoading.value = true
        viewModelScope.launch {
            val result = repository.signup(email, password, userType)
            _signupResult.value = result
            _isLoading.value = false
        }
    }

    fun login(email: String, password: String) {
        _isLoading.value = true
        viewModelScope.launch {
            val result = repository.login(email, password)
            _loginResult.value = result
            _isLoading.value = false
        }
    }

    fun logout() {
        repository.logout()
    }
}
