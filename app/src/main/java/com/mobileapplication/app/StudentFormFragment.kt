package com.mobileapplication.app

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import com.mobileapplication.app.databinding.FragmentStudentFormBinding

/** Experiment 8: a form for student name, roll number and course. */
class StudentFormFragment : Fragment(R.layout.fragment_student_form) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val binding = FragmentStudentFormBinding.bind(view)
        binding.submit.setOnClickListener {
            val name = binding.name.text.toString().trim()
            val roll = binding.roll.text.toString().trim()
            binding.nameLayout.error = if (name.isEmpty()) getString(R.string.error_name) else null
            binding.rollLayout.error = if (roll.isEmpty()) getString(R.string.error_roll) else null

            if (name.isNotEmpty() && roll.isNotEmpty()) {
                val course = binding.course.selectedItem.toString()
                binding.details.text = getString(R.string.student_details, name, roll, course)
            }
        }
    }
}
