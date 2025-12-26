package com.bimcat.raddar.data.repository

import com.bimcat.raddar.domain.model.Session

interface SessionRepository {

    suspend fun getSession(): Session?

    suspend fun saveSession(session: Session)

    suspend fun clearSession()
}
