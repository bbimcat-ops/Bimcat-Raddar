package com.bimcat.raddar.data.repository.impl

import com.bimcat.raddar.data.repository.EncounterRepository
import com.bimcat.raddar.domain.model.Encounter

class EncounterRepositoryImpl : EncounterRepository {

    override suspend fun saveEncounter(encounter: Encounter) {
        // Insert en Supabase
    }

    override suspend fun getEncounters(): List<Encounter> {
        // Select histórico
        return emptyList()
    }
}
