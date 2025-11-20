package com.example.simpletimer

sealed class TimerEvent {
    data class StartTimer(val intervalMillis : Long) : TimerEvent()
    data object StopTimer : TimerEvent()
}