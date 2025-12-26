package com.bimcat.raddar.ble

data class BleDevice(
    val address: String,
    val name: String?,
    val rssi: Int,
    val lastSeenMs: Long
)

