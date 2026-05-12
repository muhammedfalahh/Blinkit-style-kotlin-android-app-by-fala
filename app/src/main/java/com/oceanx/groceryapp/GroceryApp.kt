package com.oceanx.groceryapp

import android.app.Application
import com.oceanx.groceryapp.data.local.AppDatabase

class GroceryApp : Application() {

    val database: AppDatabase by lazy {
        AppDatabase.getDatabase(this)
    }

    override fun onCreate() {
        super.onCreate()
    }
}
