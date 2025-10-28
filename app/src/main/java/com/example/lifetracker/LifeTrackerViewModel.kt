package com.example.lifetracker

import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.lifecycle.ViewModel
import androidx.compose.ui.graphics.Color
import java.text.SimpleDateFormat
import java.util.*

/**
 * 数据类：LifecycleEvent
 *
 * 用于表示一次生命周期事件的完整信息。
 * 每条事件包括：
 *  - name: 生命周期方法名（如 "onCreate", "onStart"...）
 *  - timestamp: 事件发生时间（格式化为 HH:mm:ss）
 *  - color: 显示在 UI 中的背景色（区分不同生命周期）
 */
data class LifecycleEvent(
    val name: String,
    val timestamp: String,
    val color: Color
)

/**
 * LifeTrackerViewModel
 *
 * A ViewModel responsible for managing and storing lifecycle event data.
 * It automatically retains data during configuration changes (such as screen rotation) and is not destroyed.
 * It also automatically refreshes the interface through Compose's state system.
 */
class LifeTrackerViewModel : ViewModel() {
    private val _events = mutableStateListOf<LifecycleEvent>()
    val events: SnapshotStateList<LifecycleEvent> = _events

    fun addEvent(name: String) {
        val timestamp = SimpleDateFormat("HH:mm:ss", Locale.getDefault()).format(Date())
        val color = when (name) {
            "onCreate" -> Color(0xFF4CAF50)
            "onStart" -> Color(0xFF2196F3)
            "onResume" -> Color(0xFF03A9F4)
            "onPause" -> Color(0xFFFFC107)
            "onStop" -> Color(0xFFF44336)
            "onDestroy" -> Color(0xFF9E9E9E)
            else -> Color.Gray
        }
        _events.add(0, LifecycleEvent(name, timestamp, color))
    }
}
