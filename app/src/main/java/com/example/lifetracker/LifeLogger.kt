package com.example.lifetracker

import androidx.lifecycle.DefaultLifecycleObserver
import androidx.lifecycle.LifecycleOwner

/**
 * LifeLogger class: Customizes a lifecycle observer.
 * It implements the DefaultLifecycleObserver interface.
 * It is automatically called by the system when the activity or fragment's lifecycle changes.
 *
 * Purpose:
 * When an activity enters the onCreate, onStart, or onResume phases,
 * it automatically calls the corresponding method and notifies the external system through the onEvent callback function.
 */
class LifeLogger(private val onEvent: (String) -> Unit) : DefaultLifecycleObserver {
    override fun onCreate(owner: LifecycleOwner) = onEvent("onCreate")
    override fun onStart(owner: LifecycleOwner) = onEvent("onStart")
    override fun onResume(owner: LifecycleOwner) = onEvent("onResume")
    override fun onPause(owner: LifecycleOwner) = onEvent("onPause")
    override fun onStop(owner: LifecycleOwner) = onEvent("onStop")
    override fun onDestroy(owner: LifecycleOwner) = onEvent("onDestroy")
}
