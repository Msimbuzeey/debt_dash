package com.example.joyride7

import android.app.Application
import com.example.joyride7.di.AppContainer
import com.example.joyride7.di.AppDataContainer

class DebtDashApplication: Application() {

    /**
     * AppContainer instance used by the rest of classes to obtain dependencies
     */
//    lateinit var userPreferencesRepository: UserPreferencesRepository
    lateinit var container: AppContainer

    override fun onCreate() {
        super.onCreate()
        container = AppDataContainer(this)
    }
}
