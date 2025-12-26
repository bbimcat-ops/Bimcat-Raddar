package com.bimcat.raddar.data.repository.impl

import com.bimcat.raddar.data.repository.SettingsRepository
import com.bimcat.raddar.domain.model.Settings

class SettingsRepositoryImpl : SettingsRepository {

    override suspend fun getSettings(): Settings? {
        // Puede venir de Supabase o local (decisión futura)
        return null
    }

    override suspend fun saveSettings(settings: Settings) {
        // Guardado (upsert) futuro
    }
}
