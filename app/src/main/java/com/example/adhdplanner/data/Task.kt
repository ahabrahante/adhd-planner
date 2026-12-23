package com.example.adhdplanner.data

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Core task entity (MVP). One row = one task in the Comprehensive To-Do List.
 * selectedForDate != null means it is in "Hoy" for that date (ISO yyyy-MM-dd).
 * plannedStart/plannedEnd are minutes since midnight (0..1439) for that day.
 */
@Entity(tableName = "tasks")
data class Task(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val title: String,
    val isDone: Boolean = false,
    val createdAt: Long = System.currentTimeMillis(),
    val completedAt: Long? = null,
    val selectedForDate: String? = null,
    val plannedStart: Int? = null,
    val plannedEnd: Int? = null
)
