package com.example.uniapp.ui.student.applications

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.uniapp.data.models.ApplicationDTO
import com.example.uniapp.databinding.ItemStudentApplicationBinding
import com.example.uniapp.utils.Constants

class StudentApplicationAdapter :
    RecyclerView.Adapter<StudentApplicationAdapter.ViewHolder>() {

    private var applications = mutableListOf<ApplicationDTO>()

    inner class ViewHolder(private val binding: ItemStudentApplicationBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(application: ApplicationDTO) {
            binding.apply {
                teacherNameText.text = application.teacherName
                statusText.text = toStatusRu(application.appStatus)
                statusText.setTextColor(
                    when (application.appStatus) {
                        "WAITING" -> 0xFFFFA500.toInt()
                        "ACCEPTED" -> 0xFF008000.toInt()
                        "DENIED" -> 0xFFFF0000.toInt()
                        else -> 0xFF000000.toInt()
                    }
                )
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        return ViewHolder(
            ItemStudentApplicationBinding.inflate(
                LayoutInflater.from(parent.context),
                parent,
                false
            )
        )
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(applications[position])
    }

    override fun getItemCount() = applications.size

    fun submitList(newApplications: List<ApplicationDTO>) {
        applications.clear()
        applications.addAll(newApplications)
        notifyDataSetChanged()
    }

    private fun toStatusRu(value: String?): String {
        return when (value) {
            "WAITING" -> Constants.ApplicationStatus.WAITING
            "ACCEPTED" -> Constants.ApplicationStatus.ACCEPTED
            "DENIED" -> Constants.ApplicationStatus.DENIED
            null -> "-"
            else -> value
        }
    }
}
