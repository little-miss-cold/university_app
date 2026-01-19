package com.example.uniapp.ui.student

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.uniapp.R
import com.example.uniapp.data.preferences.TokenManager
import com.example.uniapp.databinding.FragmentStudentNavigationBinding

class StudentNavigationFragment : Fragment() {

    private var _binding: FragmentStudentNavigationBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentStudentNavigationBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val email = TokenManager.getEmail(requireContext()) ?: "User"
        binding.userEmailText.text = email

        binding.profileButton.setOnClickListener {
            findNavController().navigate(R.id.action_studentNavigationFragment_to_studentProfileFragment)
        }

        binding.applicationsButton.setOnClickListener {
            findNavController().navigate(R.id.action_studentNavigationFragment_to_studentApplicationsFragment)
        }

        binding.messagesButton.setOnClickListener {
            Toast.makeText(requireContext(), "Messages - Coming soon", Toast.LENGTH_SHORT).show()
        }

        binding.searchButton.setOnClickListener {
            findNavController().navigate(R.id.action_studentNavigationFragment_to_searchFragment)
        }

        binding.logoutButton.setOnClickListener {
            TokenManager.logout(requireContext())
            findNavController().navigate(R.id.action_global_loginFragment)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
