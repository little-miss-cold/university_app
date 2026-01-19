package com.example.uniapp.ui.student.search

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.uniapp.data.models.TeacherProfileDTO
import com.example.uniapp.databinding.ItemTeacherCardBinding
import com.example.uniapp.utils.Constants

class TeacherCardAdapter(
    private val onItemClick: (TeacherProfileDTO) -> Unit
) : RecyclerView.Adapter<TeacherCardAdapter.ViewHolder>() {

    private var teachers = mutableListOf<TeacherProfileDTO>()

    inner class ViewHolder(private val binding: ItemTeacherCardBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(teacher: TeacherProfileDTO) {
            binding.apply {
                nameText.text = teacher.fullName ?: "Unknown"
                levelText.text = toLevelRu(teacher.teacherLevel)
                degreeText.text = toDegreeRu(teacher.degree)
                interestsText.text = teacher.interests?.take(100) ?: "No interests"
                root.setOnClickListener { onItemClick(teacher) }
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        return ViewHolder(
            ItemTeacherCardBinding.inflate(
                LayoutInflater.from(parent.context),
                parent,
                false
            )
        )
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(teachers[position])
    }

    override fun getItemCount() = teachers.size

    fun submitList(newTeachers: List<TeacherProfileDTO>) {
        teachers.clear()
        teachers.addAll(newTeachers)
        notifyDataSetChanged()
    }

    private fun toLevelRu(value: String?): String {
        return when (value) {
            "TEACHER_ASSISTANT" -> Constants.TeacherLevels.TEACHER_ASSISTANT
            "TEACHER" -> Constants.TeacherLevels.TEACHER
            "SENIOR_TEACHER" -> Constants.TeacherLevels.SENIOR_TEACHER
            "ASSOCIATE_PROFESSOR" -> Constants.TeacherLevels.ASSOCIATE_PROFESSOR
            "PROFESSOR" -> Constants.TeacherLevels.PROFESSOR
            null -> "-"
            else -> value
        }
    }

    private fun toDegreeRu(value: String?): String {
        return when (value) {
            "NONE" -> Constants.Degrees.NONE
            "PHD" -> Constants.Degrees.PHD
            "DOCTOR" -> Constants.Degrees.DOCTOR
            null -> "-"
            else -> value
        }
    }
}
