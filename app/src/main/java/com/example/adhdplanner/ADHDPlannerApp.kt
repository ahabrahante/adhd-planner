package com.example.adhdplanner

import android.app.Application
import com.example.adhdplanner.data.AppDatabase

class ADHDPlannerApp : Application() {
    val database: AppDatabase by lazy { AppDatabase.getInstance(this) }
}
