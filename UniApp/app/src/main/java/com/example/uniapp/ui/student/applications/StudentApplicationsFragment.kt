package com.example.uniapp.ui.student.applications

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.uniapp.databinding.FragmentStudentApplicationsBinding

class StudentApplicationsFragment : Fragment() {

    private var _binding: FragmentStudentApplicationsBinding? = null
    private val binding get() = _binding!!

    private val viewModel: StudentApplicationsViewModel by viewModels()
    private lateinit var adapter: StudentApplicationAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentStudentApplicationsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerView()

        // observe data
        viewModel.applications.observe(viewLifecycleOwner) { apps ->
            adapter.submitList(apps)
            binding.emptyText.visibility = if (apps.isEmpty()) View.VISIBLE else View.GONE
        }

        viewModel.isLoading.observe(viewLifecycleOwner) { isLoading ->
            binding.progressBar.visibility = if (isLoading) View.VISIBLE else View.GONE
        }

        viewModel.error.observe(viewLifecycleOwner) { error ->
            if (!error.isNullOrEmpty()) {
                Toast.makeText(requireContext(), error, Toast.LENGTH_SHORT).show()
            }
        }

        // load applications
        viewModel.loadApplications()
    }

    private fun setupRecyclerView() {
        adapter = StudentApplicationAdapter()
        binding.applicationsRecyclerView.layoutManager = LinearLayoutManager(requireContext())
        binding.applicationsRecyclerView.adapter = adapter
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
