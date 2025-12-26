package com.bimcat.raddar.data.repository

import com.bimcat.raddar.domain.model.Settings

interface SettingsRepository {

    suspend fun getSettings(): Settings?

    suspend fun saveSettings(settings: Settings)
}
