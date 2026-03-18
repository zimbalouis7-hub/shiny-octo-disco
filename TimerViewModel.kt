package com.example.app

import kotlin.time.Duration
import kotlin.time.ExperimentalTime

// Enum representing app modes
enum class AppMode {
    TIMER,
    STOPWATCH
}

// Data class representing the UI state of the Timer or Stopwatch
data class TimerUiState(
    val mode: AppMode,
    val elapsedSeconds: Int = 0,
    val laps: List<Int> = emptyList()
) {

    // Function to record a lap
    fun recordLap(): TimerUiState {
        // Adding the current elapsed time to laps
        return this.copy(laps = laps + elapsedSeconds)
    }

    // Function to reset laps
    fun resetLaps(): TimerUiState {
        // Resetting the laps and keeping the current elapsed time
        return this.copy(laps = emptyList())
    }
}

// Additional functions to manage stopwatch and timer state can be added here.
