package com.mobileapplication.app

import android.os.Bundle
import android.view.View
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import com.mobileapplication.app.databinding.FragmentTextColorBinding

/** Experiment 5: changes the text colour on each button press. */
class TextColorFragment : Fragment(R.layout.fragment_text_color) {

    private val colors = listOf(
        R.string.color_blue to R.color.blue,
        R.string.color_red to R.color.sample_red,
        R.string.color_green to R.color.sample_green,
        R.string.color_purple to R.color.sample_purple,
        R.string.color_black to R.color.ink
    )
    private var index = 0

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val binding = FragmentTextColorBinding.bind(view)
        index = savedInstanceState?.getInt(KEY_INDEX) ?: index

        fun render() {
            val (name, color) = colors[index]
            binding.sample.setTextColor(ContextCompat.getColor(requireContext(), color))
            binding.colorName.setText(name)
        }

        binding.change.setOnClickListener {
            index = (index + 1) % colors.size
            render()
        }
        render()
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putInt(KEY_INDEX, index)
    }

    private companion object {
        const val KEY_INDEX = "index"
    }
}
