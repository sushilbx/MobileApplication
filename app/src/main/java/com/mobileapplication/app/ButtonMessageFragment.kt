package com.mobileapplication.app

import android.os.Bundle
import android.view.View
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import com.mobileapplication.app.databinding.FragmentButtonMessageBinding

/** Experiment 2: shows a message when a button is clicked. */
class ButtonMessageFragment : Fragment(R.layout.fragment_button_message) {

    private var clicks = 0

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val binding = FragmentButtonMessageBinding.bind(view)
        clicks = savedInstanceState?.getInt(KEY_CLICKS) ?: clicks

        fun render() {
            binding.empty.isVisible = clicks == 0
            binding.messagePanel.isVisible = clicks > 0
            binding.count.text = resources.getQuantityString(R.plurals.click_count, clicks, clicks)
        }

        binding.show.setOnClickListener {
            clicks++
            render()
        }
        binding.clear.setOnClickListener {
            clicks = 0
            render()
        }
        render()
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putInt(KEY_CLICKS, clicks)
    }

    private companion object {
        const val KEY_CLICKS = "clicks"
    }
}
