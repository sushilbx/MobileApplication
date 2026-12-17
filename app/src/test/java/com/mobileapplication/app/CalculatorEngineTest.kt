package com.mobileapplication.app

import org.junit.Assert.assertEquals
import org.junit.Test

class CalculatorEngineTest {

    private val engine = CalculatorEngine()

    private fun press(keys: String): String {
        keys.forEach {
            when (it) {
                '+' -> engine.operator(CalculatorEngine.PLUS)
                '-' -> engine.operator(CalculatorEngine.MINUS)
                '=' -> engine.equals()
                '.' -> engine.point()
                'C' -> engine.clear()
                '<' -> engine.delete()
                else -> engine.digit(it)
            }
        }
        return engine.display
    }

    @Test fun adds() = assertEquals("42", press("24+18="))
    @Test fun subtracts() = assertEquals("95", press("120-25="))
    @Test fun negativeResult() = assertEquals("−5", press("3-8="))
    @Test fun continuesFromNegativeResult() = assertEquals("5", press("3-8=+10="))
    @Test fun decimalsAreExact() = assertEquals("0.3", press(".1+.2="))
    @Test fun chainsOperations() = assertEquals("12", press("10+5-3="))
    @Test fun secondOperatorReplacesFirst() = assertEquals("6", press("9+-3="))
    @Test fun deletesLastDigit() = assertEquals("12", press("123<"))
    @Test fun clears() = assertEquals("0", press("12+3C"))
    @Test fun equalsAloneDoesNothing() = assertEquals("7", press("7="))
}
