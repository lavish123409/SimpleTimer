package com.example.simpletimer.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.simpletimer.TimerEvent
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.launch

// * We need viewmodel from androidx.lifecycle because if we will use normal viewmodel class
// * then if the theme is changed (dark to light or vice versa) or screen is rotated, then android
// * destroys the activity and re-creates it initializing the viewmodel with default values
// * So, it means that if user rotted the screen by mistake then the state value will be lost (like
// * the value in text field will become empty)

class MainScreenViewModel : ViewModel() {
    private val _timerEvent = MutableSharedFlow<TimerEvent>()
    val timerEvent = _timerEvent.asSharedFlow()

    var duration by mutableStateOf("")
        private set
    var durationError by mutableStateOf("")
        private set
    var isTimerRunning by mutableStateOf(false)
        private set
//    var durationError by mutableStateOf("")
//        private set

    fun changeDuration(newDuration : String) {
        duration = newDuration
    }

    private fun getDuration() : Long {

        if(duration.isEmpty()) {
            durationError = "Enter some value to start the timer"
            return -1
        }

        val intervalMillis = (duration.toDouble() * 60 * 1000L).toLong()
        return intervalMillis
    }

    fun startTimer() {
        val intervalMillis = getDuration()
        if(intervalMillis == -1L) return

        isTimerRunning = true
        viewModelScope.launch {
            _timerEvent.emit(TimerEvent.StartTimer(intervalMillis))
        }

    }

    fun stopTimer() {

        viewModelScope.launch {
            _timerEvent.emit(TimerEvent.StopTimer)
        }
        isTimerRunning = false
        changeDuration("")

    }


}