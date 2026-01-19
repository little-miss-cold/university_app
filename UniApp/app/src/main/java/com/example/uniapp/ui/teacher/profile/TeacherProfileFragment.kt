package com.example.uniapp.ui.teacher.profile

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.example.uniapp.R
import com.example.uniapp.data.models.TeacherProfileDTO
import com.example.uniapp.databinding.FragmentTeacherProfileBinding
import com.example.uniapp.utils.Constants
import com.example.uniapp.utils.TeacherLevel
import com.example.uniapp.utils.Degrees

class TeacherProfileFragment : Fragment() {
    private lateinit var binding: FragmentTeacherProfileBinding
    private val viewModel: TeacherProfileViewModel by viewModels()
    private var isEditMode = false

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentTeacherProfileBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupSpinners()
        viewModel.loadProfile()

        binding.editButton.setOnClickListener { toggleEditMode() }
        binding.deleteButton.setOnClickListener { deleteProfile() }
        binding.saveButton.setOnClickListener { saveProfile() }

        viewModel.profile.observe(viewLifecycleOwner) { profile ->
            displayProfile(profile)
        }

        viewModel.isLoading.observe(viewLifecycleOwner) { isLoading ->
            binding.progressBar.visibility = if (isLoading) View.VISIBLE else View.GONE
        }

        viewModel.error.observe(viewLifecycleOwner) { error ->
            if (error.isNotEmpty()) {
                Toast.makeText(requireContext(), error, Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun setupSpinners() {
        val levelAdapter = ArrayAdapter(
            requireContext(),
            R.layout.spinner_item,
            listOf(
                TeacherLevel.TEACHER_ASSISTANT,
                TeacherLevel.TEACHER,
                TeacherLevel.SENIOR_TEACHER,
                TeacherLevel.ASSOCIATE_PROFESSOR,
                TeacherLevel.PROFESSOR
            )
        )
        binding.levelSpinner.adapter = levelAdapter

        val degreeAdapter = ArrayAdapter(
            requireContext(),
            R.layout.spinner_item,
            listOf(
                Degrees.NONE,
                Degrees.PHD,
                Degrees.DOCTOR
            )
        )
        binding.degreeSpinner.adapter = degreeAdapter
    }

    private fun displayProfile(profile: TeacherProfileDTO) {
        binding.apply {
            fullNameInput.setText(profile.fullName ?: "")
            mailAddressInput.setText(profile.mailAddress ?: "")
            availabilityInput.setText(profile.availability?.toString() ?: "")
            interestsInput.setText(profile.interests ?: "")
            projectsInput.setText(profile.projects ?: "")
            responseTimeInput.setText(profile.averageResponseTime ?: "")
            interviewLinkInput.setText(profile.interviewLink ?: "")
            tgTagInput.setText(profile.tgTag ?: "")
            vkLinkInput.setText(profile.vkLink ?: "")
        }

        profile.teacherLevel?.let { name ->
            val level = runCatching { TeacherLevel.valueOf(name) }.getOrNull()
            if (level != null) {
                val adapter = binding.levelSpinner.adapter as? ArrayAdapter<TeacherLevel>
                val index = adapter?.getPosition(level) ?: -1
                if (index >= 0) binding.levelSpinner.setSelection(index)
            }
        }

        profile.degree?.let { name ->
            val degree = runCatching { Degrees.valueOf(name) }.getOrNull()
            if (degree != null) {
                val adapter = binding.degreeSpinner.adapter as? ArrayAdapter<Degrees>
                val index = adapter?.getPosition(degree) ?: -1
                if (index >= 0) binding.degreeSpinner.setSelection(index)
            }
        }
    }

    private fun toggleEditMode() {
        isEditMode = !isEditMode
        binding.apply {
            fullNameInput.isEnabled = isEditMode
            levelSpinner.isEnabled = isEditMode
            degreeSpinner.isEnabled = isEditMode
            availabilityInput.isEnabled = isEditMode
            interestsInput.isEnabled = isEditMode
            projectsInput.isEnabled = isEditMode
            mailAddressInput.isEnabled = isEditMode
            responseTimeInput.isEnabled = isEditMode
            interviewLinkInput.isEnabled = isEditMode
            tgTagInput.isEnabled = isEditMode
            vkLinkInput.isEnabled = isEditMode

            editButton.visibility = if (isEditMode) View.GONE else View.VISIBLE
            saveButton.visibility = if (isEditMode) View.VISIBLE else View.GONE
            deleteButton.visibility = if (isEditMode) View.GONE else View.VISIBLE
        }
    }

    private fun saveProfile() {
        val selectedLevel = binding.levelSpinner.selectedItem as TeacherLevel
        val selectedDegree = binding.degreeSpinner.selectedItem as Degrees
        val profile = TeacherProfileDTO(
            userId = viewModel.profile.value?.userId,
            fullName = binding.fullNameInput.text.toString(),
            teacherLevel = selectedLevel.name,
            degree = selectedDegree.name,
            availability = binding.availabilityInput.text.toString().toIntOrNull(),
            interests = binding.interestsInput.text.toString(),
            projects = binding.projectsInput.text.toString(),
            mailAddress = binding.mailAddressInput.text.toString(),
            averageResponseTime = binding.responseTimeInput.text.toString(),
            interviewLink = binding.interviewLinkInput.text.toString(),
            tgTag = binding.tgTagInput.text.toString(),
            vkLink = binding.vkLinkInput.text.toString()
        )

        viewModel.updateProfile(profile)
        toggleEditMode()
    }

    private fun deleteProfile() {
        androidx.appcompat.app.AlertDialog.Builder(requireContext())
            .setTitle("Delete Profile")
            .setMessage("Are you sure you want to delete your profile?")
            .setPositiveButton("Delete") { _, _ ->
                viewModel.deleteProfile()
                Toast.makeText(requireContext(), "Profile deleted", Toast.LENGTH_SHORT).show()
            }
            .setNegativeButton("Cancel", null)
            .show()
    }
}
