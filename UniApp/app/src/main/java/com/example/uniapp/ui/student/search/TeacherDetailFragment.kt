package com.example.uniapp.ui.student.search

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.navArgs
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.example.uniapp.databinding.FragmentTeacherDetailBinding
import com.example.uniapp.utils.Constants

class TeacherDetailFragment : Fragment() {

    private var _binding: FragmentTeacherDetailBinding? = null
    private val binding get() = _binding!!

    private val viewModel: SearchViewModel by activityViewModels()
    private val args: TeacherDetailFragmentArgs by navArgs()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentTeacherDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val teacherId = args.teacherId

        viewModel.selectedTeacher.observe(viewLifecycleOwner) { teacher ->
            if (teacher != null && teacher.userId == teacherId) {
                displayTeacher(teacher)
            }
        }

        viewModel.error.observe(viewLifecycleOwner) { error ->
            if (!error.isNullOrEmpty()) {
                Toast.makeText(requireContext(), error, Toast.LENGTH_SHORT).show()
            }
        }

        viewModel.applicationSuccess.observe(viewLifecycleOwner) { success ->
            if (success == true) {
                Toast.makeText(requireContext(), "Application sent", Toast.LENGTH_SHORT).show()
            }
        }

        viewModel.isLoading.observe(viewLifecycleOwner) { loading ->
            binding.progressBar.visibility = if (loading) View.VISIBLE else View.GONE
        }

        if (viewModel.selectedTeacher.value == null ||
            viewModel.selectedTeacher.value?.userId != teacherId
        ) {
            viewModel.getTeacherDetail(teacherId)
        }

        binding.applyButton.setOnClickListener {
            showApplyDialog(teacherId)
        }
    }

    private fun displayTeacher(teacher: com.example.uniapp.data.models.TeacherProfileDTO) {
        binding.apply {
            nameText.text = teacher.fullName ?: ""
            levelText.text = toLevelRu(teacher.teacherLevel)
            degreeText.text = toDegreeRu(teacher.degree)
            availabilityText.text = teacher.availability?.toString() ?: ""
            interestsText.text = teacher.interests ?: ""
            projectsText.text = teacher.projects ?: ""
            mailText.text = teacher.mailAddress ?: ""
            responseTimeText.text = teacher.averageResponseTime ?: ""
            interviewLinkText.text = teacher.interviewLink ?: ""
            tgTagText.text = teacher.tgTag ?: ""
            vkLinkText.text = teacher.vkLink ?: ""
        }
    }

    private fun toLevelRu(value: String?): String {
        return when (value) {
            "TEACHER_ASSISTANT" -> Constants.TeacherLevels.TEACHER_ASSISTANT
            "TEACHER" -> Constants.TeacherLevels.TEACHER
            "SENIOR_TEACHER" -> Constants.TeacherLevels.SENIOR_TEACHER
            "ASSOCIATE_PROFESSOR" -> Constants.TeacherLevels.ASSOCIATE_PROFESSOR
            "PROFESSOR" -> Constants.TeacherLevels.PROFESSOR
            null -> ""
            else -> value
        }
    }

    private fun toDegreeRu(value: String?): String {
        return when (value) {
            "NONE" -> Constants.Degrees.NONE
            "PHD" -> Constants.Degrees.PHD
            "DOCTOR" -> Constants.Degrees.DOCTOR
            null -> ""
            else -> value
        }
    }

    private fun showApplyDialog(teacherId: Long) {
        val input = EditText(requireContext()).apply {
            hint = "Комментарий для преподавателя (темы, которыми вы интересуетесь)"
            minLines = 2
        }

        MaterialAlertDialogBuilder(requireContext())
            .setTitle("Отправить заявку на научное руководство?")
            .setMessage("Вы можете добавить комментарий для преподавателя")
            .setView(input)
            .setPositiveButton("Отправить") { _, _ ->
                val comment = input.text.toString().trim().ifEmpty { null }
                viewModel.applyToTeacher(teacherId, comment)
            }
            .setNegativeButton("Закрыть", null)
            .show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
