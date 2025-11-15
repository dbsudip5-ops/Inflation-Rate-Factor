package com.example.myapplication

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel


class InflationViewModel : ViewModel() {
    private val _result = MutableLiveData<String>()
    val result: LiveData<String> get() = _result

    fun calculateInflation(oldPrice: String, newPrice: String) {
        if (oldPrice.isEmpty() || newPrice.isEmpty()) {
            _result.value = "Please enter both prices"
            return
        }

        val old = oldPrice.toDoubleOrNull()
        val new = newPrice.toDoubleOrNull()

        if (old == null || new == null) {
            _result.value = "Invalid numbers"
            return
        }

        if (old == 0.0) {
            _result.value = "Old price cannot be zero"
            return
        }

        val factor = new / old
        val rate = (factor - 1) * 100

        _result.value = "Inflation Factor: %.3f\nInflation Rate: %.2f%%".format(factor, rate)
    }
}
