package com.mobileapplication.app

import android.app.DatePickerDialog
import android.os.Bundle
import android.view.View
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import com.mobileapplication.app.databinding.FragmentPickDateBinding
import java.text.DateFormat
import java.util.Calendar

/** Experiment 13: selects a date with a DatePicker. */
class PickDateFragment : Fragment(R.layout.fragment_pick_date) {

    private var chosen: Calendar? = null
    private var dialog: DatePickerDialog? = null

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val binding = FragmentPickDateBinding.bind(view)
        savedInstanceState?.getLong(KEY_DATE, NO_DATE)?.takeIf { it != NO_DATE }?.let {
            chosen = Calendar.getInstance().apply { timeInMillis = it }
        }

        fun render() {
            binding.date.text = chosen
                ?.let { DateFormat.getDateInstance(DateFormat.LONG).format(it.time) }
                ?: getString(R.string.no_date)
        }

        binding.choose.setOnClickListener {
            if (dialog?.isShowing == true) return@setOnClickListener
            val start = chosen ?: Calendar.getInstance()
            dialog = DatePickerDialog(
                requireContext(),
                { _, year, month, day ->
                    chosen = Calendar.getInstance().apply {
                        clear()
                        set(year, month, day)
                    }
                    render()
                },
                start.get(Calendar.YEAR),
                start.get(Calendar.MONTH),
                start.get(Calendar.DAY_OF_MONTH)
            ).also {
                it.setButton(DatePickerDialog.BUTTON_POSITIVE, getString(R.string.save), it)
                it.show()
                // The app theme would otherwise give these buttons white text on a white dialog.
                val blue = ContextCompat.getColor(requireContext(), R.color.blue)
                it.getButton(DatePickerDialog.BUTTON_POSITIVE).setTextColor(blue)
                it.getButton(DatePickerDialog.BUTTON_NEGATIVE).setTextColor(blue)
            }
        }
        render()
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putLong(KEY_DATE, chosen?.timeInMillis ?: NO_DATE)
    }

    override fun onDestroyView() {
        dialog?.dismiss()
        dialog = null
        super.onDestroyView()
    }

    private companion object {
        const val KEY_DATE = "date"
        const val NO_DATE = Long.MIN_VALUE
    }
}
