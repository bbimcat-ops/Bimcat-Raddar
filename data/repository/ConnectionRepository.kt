package com.bimcat.raddar.data.repository

import com.bimcat.raddar.domain.model.Connection

interface ConnectionRepository {

    suspend fun createConnection(connection: Connection)

    suspend fun getConnections(): List<Connection>
}
