package com.example.lifetracker

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.viewmodel.compose.viewModel

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            // Creating a ViewModel
            val trackerViewModel: LifeTrackerViewModel = viewModel()

            // Register lifecycle monitoring
            lifecycle.addObserver(LifeLogger { event ->
                trackerViewModel.addEvent(event)
            })

            // Display the Compose interface
            LifeTrackerScreen(trackerViewModel)
        }
    }
}
