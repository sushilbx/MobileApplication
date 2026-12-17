package com.mobileapplication.app

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.mobileapplication.app.databinding.FragmentToastBinding

/** Experiment 7: shows a Toast message. */
class ToastFragment : Fragment(R.layout.fragment_toast) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val binding = FragmentToastBinding.bind(view)
        binding.showToast.setOnClickListener {
            Toast.makeText(requireContext(), R.string.toast_message, Toast.LENGTH_SHORT).show()
        }
    }
}
