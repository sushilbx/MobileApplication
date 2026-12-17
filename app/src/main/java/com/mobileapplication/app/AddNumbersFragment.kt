package com.mobileapplication.app

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import com.mobileapplication.app.databinding.FragmentAddNumbersBinding
import java.math.BigDecimal

/** Experiment 3: adds two numbers. */
class AddNumbersFragment : Fragment(R.layout.fragment_add_numbers) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val binding = FragmentAddNumbersBinding.bind(view)
        binding.add.setOnClickListener {
            val first = binding.first.text.toString().toBigDecimalOrNull()
            val second = binding.second.text.toString().toBigDecimalOrNull()
            binding.firstLayout.error = if (first == null) getString(R.string.error_number) else null
            binding.secondLayout.error = if (second == null) getString(R.string.error_number) else null

            binding.result.text = if (first != null && second != null) {
                format(first + second)
            } else {
                getString(R.string.no_result)
            }
        }
    }

    private fun format(value: BigDecimal): String =
        if (value.signum() == 0) "0" else value.stripTrailingZeros().toPlainString()
}
