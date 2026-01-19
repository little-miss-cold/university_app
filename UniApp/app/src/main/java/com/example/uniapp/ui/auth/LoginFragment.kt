package com.example.uniapp.ui.auth

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.example.uniapp.data.preferences.TokenManager
import com.example.uniapp.databinding.FragmentLoginBinding

class LoginFragment : Fragment() {
    private lateinit var binding: FragmentLoginBinding
    private val viewModel: AuthViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentLoginBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.loginButton.setOnClickListener {
            val email = binding.emailInput.text.toString().trim()
            val password = binding.passwordInput.text.toString()

            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(requireContext(), "Please fill all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            viewModel.login(email, password)
        }

        binding.signupLink.setOnClickListener {
            findNavController().navigate(com.example.uniapp.R.id.action_loginFragment_to_signupFragment)
        }

        viewModel.loginResult.observe(viewLifecycleOwner) { result ->
            result.onSuccess { response ->
                TokenManager.saveToken(
                    requireContext(),
                    response.token,
                    response.userId,
                    response.userType,
                    response.email
                )

                val action = if (response.userType == "TEACHER") {
                    com.example.uniapp.R.id.action_loginFragment_to_teacherNavigation
                } else {
                    com.example.uniapp.R.id.action_loginFragment_to_studentNavigation
                }
                findNavController().navigate(action)
            }.onFailure { error ->
                Toast.makeText(
                    requireContext(),
                    "Login failed: ${error.message}",
                    Toast.LENGTH_SHORT
                ).show()
                Log.e("signup", "${error.message}")
            }
        }

        viewModel.isLoading.observe(viewLifecycleOwner) { isLoading ->
            binding.loginButton.isEnabled = !isLoading
        }
    }
}