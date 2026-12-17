package com.mobileapplication.app

import android.os.Bundle
import android.view.View
import android.widget.RadioButton
import androidx.fragment.app.Fragment
import com.mobileapplication.app.databinding.FragmentGenderBinding

/** Experiment 12: selects gender with radio buttons. */
class GenderFragment : Fragment(R.layout.fragment_gender) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val binding = FragmentGenderBinding.bind(view)
        binding.submit.setOnClickListener {
            val chosen = view.findViewById<RadioButton>(binding.gender.checkedRadioButtonId)
            binding.result.text = chosen?.text ?: getString(R.string.nothing_selected)
        }
    }
}
