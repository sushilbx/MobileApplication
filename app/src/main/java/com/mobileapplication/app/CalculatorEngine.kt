package com.mobileapplication.app

import java.io.Serializable
import java.math.BigDecimal

/** Addition and subtraction logic, kept apart from the screen so it can be unit tested. */
class CalculatorEngine : Serializable {

    var display = "0"
        private set
    var expression = ""
        private set

    private var stored: BigDecimal? = null
    private var operator: Char? = null
    private var startNewNumber = true

    fun digit(digit: Char) {
        if (!startNewNumber && display.count(Char::isDigit) >= MAX_DIGITS) return
        if (startNewNumber && operator == null) expression = ""
        display = if (startNewNumber || display == "0") digit.toString() else display + digit
        startNewNumber = false
    }

    fun point() {
        if (startNewNumber) {
            if (operator == null) expression = ""
            display = "0."
            startNewNumber = false
        } else if ('.' !in display) {
            display += "."
        }
    }

    fun operator(next: Char) {
        // Pressing + or − twice only changes the operator.
        val value = if (operator != null && !startNewNumber) calculate() else current()
        stored = value
        operator = next
        display = format(value)
        expression = "$display $next"
        startNewNumber = true
    }

    fun equals() {
        val op = operator ?: return
        expression = "${format(stored!!)} $op ${format(current())} ="
        display = format(calculate())
        stored = null
        operator = null
        startNewNumber = true
    }

    fun delete() {
        if (startNewNumber) return
        display = display.dropLast(1).ifEmpty { "0" }
    }

    fun clear() {
        display = "0"
        expression = ""
        stored = null
        operator = null
        startNewNumber = true
    }

    private fun current() = display.replace(MINUS, '-').toBigDecimal()

    private fun calculate(): BigDecimal =
        if (operator == PLUS) stored!! + current() else stored!! - current()

    private fun format(value: BigDecimal): String {
        if (value.signum() == 0) return "0"
        return value.stripTrailingZeros().toPlainString().replace('-', MINUS)
    }

    companion object {
        const val PLUS = '+'
        const val MINUS = '\u2212'
        private const val MAX_DIGITS = 12
        private const val serialVersionUID = 1L
    }
}
