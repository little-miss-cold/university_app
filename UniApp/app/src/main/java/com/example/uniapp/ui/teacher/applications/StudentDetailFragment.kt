package com.example.uniapp.ui.teacher.applications

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.navArgs
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.example.uniapp.data.models.StudentProfileDTO
import com.example.uniapp.databinding.FragmentStudentDetailBinding

class StudentDetailFragment : Fragment() {

    private var _binding: FragmentStudentDetailBinding? = null
    private val binding get() = _binding!!

    private val args: StudentDetailFragmentArgs by navArgs()
    private val viewModel: TeacherApplicationsViewModel by viewModels()

    private var applicationId: Long = -1L
    private var studentId: Long = -1L

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        applicationId = args.applicationId
        studentId = args.studentId
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentStudentDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        viewModel.studentProfile.observe(viewLifecycleOwner) { profile ->
            if (profile != null && profile.userId == studentId) {
                displayStudent(profile)
            }
        }

        viewModel.selectedApplication.observe(viewLifecycleOwner) { app ->
            if (app != null && app.applicationId == applicationId) {
                binding.statusText.text = app.appStatus
                binding.commentText.text = app.appComment ?: "Нет комментария"
            }
        }

        viewModel.isLoading.observe(viewLifecycleOwner) { loading ->
            binding.progressBar.visibility = if (loading) View.VISIBLE else View.GONE
        }

        viewModel.error.observe(viewLifecycleOwner) { error ->
            if (!error.isNullOrEmpty()) {
                Toast.makeText(requireContext(), error, Toast.LENGTH_SHORT).show()
            }
        }

        // Load data
        viewModel.loadStudentProfile(studentId)
        viewModel.loadApplication(applicationId)

        binding.acceptButton.setOnClickListener { confirmChangeStatus("ACCEPTED") }
        binding.rejectButton.setOnClickListener { confirmChangeStatus("DENIED") }
    }

    private fun displayStudent(profile: StudentProfileDTO) {
        binding.apply {
            studentNameText.text = profile.fullName ?: ""
            courseText.text = profile.course?.toString() ?: ""
            departmentText.text = profile.department ?: ""
            groupText.text = profile.groupName ?: ""
            averageGradeText.text = profile.averageGrade?.toPlainString() ?: ""
            workExperienceText.text = profile.workExperience ?: ""
            extraCreditsText.text = profile.extraCredits ?: ""
            mailText.text = profile.mailAddress ?: ""
            tgTagText.text = profile.tgTag ?: ""
            vkLinkText.text = profile.vkLink ?: ""
        }
    }

    private fun confirmChangeStatus(newStatus: String) {
        val msg = if (newStatus == "ACCEPTED") "Принять заявку?" else "Отклонить эту заявку?"
        MaterialAlertDialogBuilder(requireContext())
            .setTitle("Подтвердить")
            .setMessage(msg)
            .setPositiveButton("Да") { _, _ ->
                viewModel.updateApplicationStatus(applicationId, newStatus)
                Toast.makeText(requireContext(), "Новый статус заявки $newStatus", Toast.LENGTH_SHORT).show()
            }
            .setNegativeButton("Нет", null)
            .show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
