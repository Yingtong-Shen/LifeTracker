package com.example.lifetracker

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

/**
 * LifeTrackerScreen:
 * Main interface function, using Jetpack Compose to implement the lifecycle event log display.
 *
 * Functions:
 * - Get the lifecycle event list from the ViewModel.
 * - Display the event log in real time using LazyColumn.
 * - Pop up a Snackbar prompt each time a new event occurs.
 * - Use Scaffold to implement the overall layout structure (including TopAppBar + content area).
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LifeTrackerScreen(viewModel: LifeTrackerViewModel = androidx.lifecycle.viewmodel.compose.viewModel()) {
    val events = viewModel.events
    val snackbarHostState = remember { SnackbarHostState() }

    Scaffold(
        topBar = { CenterAlignedTopAppBar(title = { Text("LifeTracker Logger") }) },
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { padding ->
        Column(modifier = Modifier.padding(padding)) {
            LazyColumn(modifier = Modifier.fillMaxSize()) {
                items(events) { event ->
                    Card(
                        modifier = Modifier
                            .padding(8.dp)
                            .fillMaxWidth(),
                        colors = CardDefaults.cardColors(containerColor = event.color)
                    ) {
                        Text(
                            text = "${event.timestamp} - ${event.name}",
                            modifier = Modifier.padding(12.dp),
                            color = MaterialTheme.colorScheme.onPrimary
                        )
                    }
                }
            }
        }
        if (events.isNotEmpty()) {
            LaunchedEffect(events.first()) {
                snackbarHostState.showSnackbar("Lifecycle: ${events.first().name}")
            }
        }
    }
}
