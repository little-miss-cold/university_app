package com.example.uniapp.ui.student.search

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.uniapp.R
import com.example.uniapp.data.models.TeacherProfileDTO
import com.example.uniapp.databinding.FragmentSearchBinding

class SearchFragment : Fragment() {

    private var _binding: FragmentSearchBinding? = null
    private val binding get() = _binding!!

    // Shared between SearchFragment and TeacherDetailFragment
    private val viewModel: SearchViewModel by activityViewModels()

    private lateinit var adapter: TeacherCardAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentSearchBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerView()

        viewModel.teachers.observe(viewLifecycleOwner) { teachers ->
            adapter.submitList(teachers)
            binding.emptyText.visibility = if (teachers.isEmpty()) View.VISIBLE else View.GONE
        }

        viewModel.isLoading.observe(viewLifecycleOwner) { loading ->
            binding.progressBar.visibility = if (loading) View.VISIBLE else View.GONE
        }

        viewModel.error.observe(viewLifecycleOwner) { error ->
            if (!error.isNullOrEmpty()) {
                Toast.makeText(requireContext(), error, Toast.LENGTH_SHORT).show()
            }
        }

        // Load teachers when fragment is first opened
        if (viewModel.teachers.value == null) {
            viewModel.loadTeachers()
        }
    }

    private fun setupRecyclerView() {
        adapter = TeacherCardAdapter { teacher ->
            onTeacherClicked(teacher)
        }
        binding.teachersRecyclerView.layoutManager = LinearLayoutManager(requireContext())
        binding.teachersRecyclerView.adapter = adapter
    }

    private fun onTeacherClicked(teacher: TeacherProfileDTO) {
        // Save selected teacher in ViewModel and navigate to detail fragment
        teacher.userId?.let { id ->
            viewModel.getTeacherDetail(id)
            val action = SearchFragmentDirections
                .actionSearchFragmentToTeacherDetailFragment(teacherId = id)
            findNavController().navigate(action)
        } ?: run {
            Toast.makeText(requireContext(), "Профиль преподавателя неполный", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
