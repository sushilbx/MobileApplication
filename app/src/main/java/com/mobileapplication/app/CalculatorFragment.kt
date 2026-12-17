package com.mobileapplication.app

import android.os.Bundle
import android.view.View
import androidx.core.os.BundleCompat
import androidx.fragment.app.Fragment
import com.mobileapplication.app.databinding.FragmentCalculatorBinding

/** Experiment 9: a calculator for addition and subtraction. */
class CalculatorFragment : Fragment(R.layout.fragment_calculator) {

    private var engine = CalculatorEngine()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val binding = FragmentCalculatorBinding.bind(view)
        savedInstanceState?.let { state ->
            BundleCompat.getSerializable(state, KEY_ENGINE, CalculatorEngine::class.java)
                ?.let { engine = it }
        }

        fun render() {
            binding.display.text = engine.display
            binding.expression.text = engine.expression
        }

        fun View.onPress(action: CalculatorEngine.() -> Unit) = setOnClickListener {
            engine.action()
            render()
        }

        with(binding) {
            listOf(
                keyZero, keyOne, keyTwo, keyThree, keyFour,
                keyFive, keySix, keySeven, keyEight, keyNine
            ).forEachIndexed { number, key -> key.onPress { digit('0' + number) } }
            keyPoint.onPress { point() }
            keyPlus.onPress { operator(CalculatorEngine.PLUS) }
            keyMinus.onPress { operator(CalculatorEngine.MINUS) }
            keyEquals.onPress { equals() }
            keyDelete.onPress { delete() }
            keyClear.onPress { clear() }
        }
        render()
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putSerializable(KEY_ENGINE, engine)
    }

    private companion object {
        const val KEY_ENGINE = "engine"
    }
}
