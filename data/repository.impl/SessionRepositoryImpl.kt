package com.bimcat.raddar.data.repository.impl

import com.bimcat.raddar.data.repository.SessionRepository
import com.bimcat.raddar.domain.model.Session

class SessionRepositoryImpl : SessionRepository {

    override suspend fun getSession(): Session? {
        // Storage seguro (DataStore / EncryptedPrefs)
        return null
    }

    override suspend fun saveSession(session: Session) {
        // Guardar access + refresh token
    }

    override suspend fun clearSession() {
        // Borrar tokens
    }
}
