package com.bimcat.raddar.ble

interface BleScanner {
    fun start(onResult: (BleDevice) -> Unit, onError: (String) -> Unit)
    fun stop()
    fun isBluetoothEnabled(): Boolean
    fun hasBle(): Boolean
}

