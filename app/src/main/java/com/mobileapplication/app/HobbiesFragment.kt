package com.mobileapplication.app

import android.os.Bundle
import android.view.View
import android.widget.CheckBox
import androidx.core.view.children
import androidx.fragment.app.Fragment
import com.mobileapplication.app.databinding.FragmentHobbiesBinding

/** Experiment 11: selects hobbies with checkboxes. */
class HobbiesFragment : Fragment(R.layout.fragment_hobbies) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val binding = FragmentHobbiesBinding.bind(view)
        binding.show.setOnClickListener {
            val chosen = binding.hobbies.children
                .filterIsInstance<CheckBox>()
                .filter { it.isChecked }
                .joinToString(", ") { it.text }
            binding.result.text = chosen.ifEmpty { getString(R.string.nothing_selected) }
        }
    }
}
