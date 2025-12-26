package com.bimcat.raddar.data.repository.impl

import com.bimcat.raddar.data.repository.ConnectionRepository
import com.bimcat.raddar.domain.model.Connection

class ConnectionRepositoryImpl : ConnectionRepository {

    override suspend fun createConnection(connection: Connection) {
        // Insert relación
    }

    override suspend fun getConnections(): List<Connection> {
        // Select conexiones
        return emptyList()
    }
}
