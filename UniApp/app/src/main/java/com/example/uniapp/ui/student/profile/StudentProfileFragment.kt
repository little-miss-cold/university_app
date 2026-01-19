package com.example.uniapp.ui.student.profile

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.example.uniapp.data.models.StudentProfileDTO
import com.example.uniapp.databinding.FragmentStudentProfileBinding
import com.example.uniapp.utils.Constants
import com.example.uniapp.R

class StudentProfileFragment : Fragment() {

    private var _binding: FragmentStudentProfileBinding? = null
    private val binding get() = _binding!!

    private val viewModel: StudentProfileViewModel by viewModels()
    private var isEditMode = false

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentStudentProfileBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupDepartmentSpinner()
        setupButtons()

        viewModel.profile.observe(viewLifecycleOwner) { profile ->
            displayProfile(profile)
        }

        viewModel.isLoading.observe(viewLifecycleOwner) { isLoading ->
            binding.progressBar.visibility = if (isLoading) View.VISIBLE else View.GONE
        }

        viewModel.error.observe(viewLifecycleOwner) { error ->
            if (!error.isNullOrEmpty()) {
                Toast.makeText(requireContext(), error, Toast.LENGTH_SHORT).show()
            }
        }

        viewModel.loadProfile()
        setEditMode(false)
    }

    private fun setupDepartmentSpinner() {
        val adapter = ArrayAdapter(
            requireContext(),
            R.layout.spinner_item,
            Constants.Departments.LIST
        ).also {
            it.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        }
        binding.departmentSpinner.adapter = adapter
    }

    private fun setupButtons() {
        binding.editButton.setOnClickListener { setEditMode(true) }
        binding.saveButton.setOnClickListener { saveProfile() }
        binding.deleteButton.setOnClickListener { confirmDeleteProfile() }
    }

    private fun setEditMode(enabled: Boolean) {
        isEditMode = enabled
        binding.apply {
            fullNameInput.isEnabled = enabled
            courseInput.isEnabled = enabled
            departmentSpinner.isEnabled = enabled
            groupInput.isEnabled = enabled
            averageGradeInput.isEnabled = enabled
            workExperienceInput.isEnabled = enabled
            extraCreditsInput.isEnabled = enabled
            mailAddressInput.isEnabled = enabled
            tgTagInput.isEnabled = enabled
            vkLinkInput.isEnabled = enabled

            editButton.visibility = if (enabled) View.GONE else View.VISIBLE
            saveButton.visibility = if (enabled) View.VISIBLE else View.GONE
            deleteButton.visibility = if (enabled) View.GONE else View.VISIBLE
        }
    }

    private fun displayProfile(profile: StudentProfileDTO) {
        binding.apply {
            fullNameInput.setText(profile.fullName ?: "")
            courseInput.setText(profile.course?.toString() ?: "")
            // department spinner selection
            profile.department?.let { dept ->
                val index = Constants.Departments.LIST.indexOf(dept)
                if (index >= 0) departmentSpinner.setSelection(index)
            }
            groupInput.setText(profile.groupName ?: "")
            averageGradeInput.setText(profile.averageGrade?.toPlainString() ?: "")
            workExperienceInput.setText(profile.workExperience ?: "")
            extraCreditsInput.setText(profile.extraCredits ?: "")
            mailAddressInput.setText(profile.mailAddress ?: "")
            tgTagInput.setText(profile.tgTag ?: "")
            vkLinkInput.setText(profile.vkLink ?: "")
        }
    }

    private fun saveProfile() {
        val fullName = binding.fullNameInput.text.toString().trim()
        val course = binding.courseInput.text.toString().toIntOrNull()
        val department = binding.departmentSpinner.selectedItem?.toString()
        val group = binding.groupInput.text.toString().trim()
        val averageGradeStr = binding.averageGradeInput.text.toString().trim()
        val workExp = binding.workExperienceInput.text.toString().trim()
        val extraCredits = binding.extraCreditsInput.text.toString().trim()
        val mail = binding.mailAddressInput.text.toString().trim()
        val tg = binding.tgTagInput.text.toString().trim()
        val vk = binding.vkLinkInput.text.toString().trim()

        if (fullName.isEmpty()) {
            Toast.makeText(requireContext(), "Full name is required", Toast.LENGTH_SHORT).show()
            return
        }
        if (course == null || course !in 1..6) {
            Toast.makeText(requireContext(), "Course must be between 1 and 6", Toast.LENGTH_SHORT).show()
            return
        }

        val avgGrade = averageGradeStr.toBigDecimalOrNull()

        val current = viewModel.profile.value
        val dto = StudentProfileDTO().apply {
            userId = current?.userId
            this.fullName = fullName
            this.course = course
            this.department = department
            this.groupName = group
            this.averageGrade = avgGrade
            this.workExperience = if (workExp.isEmpty()) null else workExp
            this.extraCredits = if (extraCredits.isEmpty()) null else extraCredits
            this.mailAddress = mail
            this.tgTag = if (tg.isEmpty()) null else tg
            this.vkLink = if (vk.isEmpty()) null else vk
        }

        viewModel.updateProfile(dto)
        setEditMode(false)
    }

    private fun confirmDeleteProfile() {
        androidx.appcompat.app.AlertDialog.Builder(requireContext())
            .setTitle("Delete Profile")
            .setMessage("Are you sure you want to clear your profile information?")
            .setPositiveButton("Delete") { _, _ ->
                viewModel.deleteProfile()
                Toast.makeText(requireContext(), "Profile cleared", Toast.LENGTH_SHORT).show()
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
