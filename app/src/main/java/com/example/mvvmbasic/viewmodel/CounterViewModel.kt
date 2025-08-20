package com.example.mvvmbasic.viewmodel



import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.mvvmbasic.model.Counter

class CounterViewModel : ViewModel() {

    private val _counter = MutableLiveData<Counter>()
    val counter: LiveData<Counter> get() = _counter

    init {
        _counter.value = Counter(0)
    }

    fun increment() {
        val current = _counter.value ?: Counter(0)
        _counter.value = Counter(current.value + 1)
    }

    fun decrement() {
        val current = _counter.value ?: Counter(0)
        _counter.value = Counter(current.value - 1)
    }
}
