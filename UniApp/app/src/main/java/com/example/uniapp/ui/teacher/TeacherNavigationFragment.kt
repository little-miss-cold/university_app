package com.example.uniapp.ui.teacher

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.uniapp.R
import com.example.uniapp.data.preferences.TokenManager
import com.example.uniapp.databinding.FragmentTeacherNavigationBinding

class TeacherNavigationFragment : Fragment() {

    private var _binding: FragmentTeacherNavigationBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentTeacherNavigationBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val email = TokenManager.getEmail(requireContext()) ?: "User"
        binding.userEmailText.text = email

        binding.profileButton.setOnClickListener {
            findNavController().navigate(R.id.action_teacherNavigationFragment_to_teacherProfileFragment)
        }

        binding.applicationsButton.setOnClickListener {
            findNavController().navigate(R.id.action_teacherNavigationFragment_to_teacherApplicationsFragment)
        }

        binding.messagesButton.setOnClickListener {
            Toast.makeText(requireContext(), "Messages - Coming soon", Toast.LENGTH_SHORT).show()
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
