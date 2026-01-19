package com.example.uniapp.ui.teacher.applications

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.uniapp.data.models.ApplicationDTO
import com.example.uniapp.databinding.ItemTeacherApplicationBinding
import com.example.uniapp.utils.Constants

class TeacherApplicationAdapter(
    private val onItemClick: (ApplicationDTO) -> Unit
) : RecyclerView.Adapter<TeacherApplicationAdapter.ViewHolder>() {

    private var applications = mutableListOf<ApplicationDTO>()

    inner class ViewHolder(private val binding: ItemTeacherApplicationBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(application: ApplicationDTO) {
            binding.apply {
                studentNameText.text = application.studentName
                statusText.text = toStatusRu(application.appStatus)
                statusText.setTextColor(
                    when (application.appStatus) {
                        "WAITING" -> 0xFFFFA500.toInt()
                        "ACCEPTED" -> 0xFF008000.toInt()
                        "DENIED" -> 0xFFFF0000.toInt()
                        else -> 0xFF000000.toInt()
                    }
                )
                root.setOnClickListener { onItemClick(application) }
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        return ViewHolder(
            ItemTeacherApplicationBinding.inflate(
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
