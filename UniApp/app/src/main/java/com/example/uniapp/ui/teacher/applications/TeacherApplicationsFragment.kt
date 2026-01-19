package com.example.uniapp.ui.teacher.applications

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.uniapp.databinding.FragmentTeacherApplicationsBinding

class TeacherApplicationsFragment : Fragment() {

    private var _binding: FragmentTeacherApplicationsBinding? = null
    private val binding get() = _binding!!

    private val viewModel: TeacherApplicationsViewModel by viewModels()
    private lateinit var adapter: TeacherApplicationAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentTeacherApplicationsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecycler()

        viewModel.applications.observe(viewLifecycleOwner) { apps ->
            adapter.submitList(apps)
            binding.emptyText.visibility = if (apps.isEmpty()) View.VISIBLE else View.GONE
        }

        viewModel.isLoading.observe(viewLifecycleOwner) { loading ->
            binding.progressBar.visibility = if (loading) View.VISIBLE else View.GONE
        }

        viewModel.error.observe(viewLifecycleOwner) { error ->
            if (!error.isNullOrEmpty()) {
                Toast.makeText(requireContext(), error, Toast.LENGTH_SHORT).show()
            }
        }

        // initial load
        viewModel.loadApplications()
    }

    private fun setupRecycler() {
        adapter = TeacherApplicationAdapter { application ->
            // navigate to StudentDetailFragment, passing applicationId & studentId
            val direction =
                TeacherApplicationsFragmentDirections
                    .actionTeacherApplicationsFragmentToStudentDetailFragment(
                        applicationId = application.applicationId,
                        studentId = application.studentId
                    )
            findNavController().navigate(direction)
        }
        binding.applicationsRecyclerView.layoutManager = LinearLayoutManager(requireContext())
        binding.applicationsRecyclerView.adapter = adapter
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
