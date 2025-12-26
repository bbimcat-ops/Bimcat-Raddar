package com.bimcat.raddar.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.bimcat.raddar.ble.AndroidBleScanner
import com.bimcat.raddar.ble.BleDevice
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class BleViewModel(app: Application) : AndroidViewModel(app) {

    private val scanner = AndroidBleScanner(app.applicationContext)

    private val _devices = MutableStateFlow<List<BleDevice>>(emptyList())
    val devices: StateFlow<List<BleDevice>> = _devices

    private val _scanning = MutableStateFlow(false)
    val scanning: StateFlow<Boolean> = _scanning

    private val _status = MutableStateFlow("Listo")
    val status: StateFlow<String> = _status

    fun startScan() {
        if (_scanning.value) return

        _status.value = "Escaneando..."
        _scanning.value = true

        scanner.start(
            onResult = { device: BleDevice -> upsert(device) },
            onError = { msg: String ->
                _status.value = msg
                _scanning.value = false
            }
        )

        // limpieza automática: saca “fantasmas” viejos cada 5s
        viewModelScope.launch {
            while (_scanning.value) {
                delay(5000)
                val now = System.currentTimeMillis()
                _devices.update { list: List<BleDevice> ->
                    list.filter { device: BleDevice ->
                        (now - device.lastSeenMs) <= 20_000
                    }.sortedByDescending { device: BleDevice ->
                        device.rssi
                    }
                }
            }
        }
    }

    fun stopScan() {
        if (!_scanning.value) return
        scanner.stop()
        _scanning.value = false
        _status.value = "Pausado"
    }

    fun clear() {
        _devices.value = emptyList()
    }

    private fun upsert(device: BleDevice) {
        _devices.update { list: List<BleDevice> ->
            val idx = list.indexOfFirst { it.address == device.address }
            val updated: List<BleDevice> = if (idx >= 0) {
                list.toMutableList().also { it[idx] = device }
            } else {
                list + device
            }
            updated.sortedByDescending { d: BleDevice -> d.rssi }
        }
    }

    override fun onCleared() {
        scanner.stop()
        super.onCleared()
    }
}