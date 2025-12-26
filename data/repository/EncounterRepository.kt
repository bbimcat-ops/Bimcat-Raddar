package com.bimcat.raddar.data.repository

import com.bimcat.raddar.domain.model.Encounter

interface EncounterRepository {

    suspend fun saveEncounter(encounter: Encounter)

    suspend fun getEncounters(): List<Encounter>
}
