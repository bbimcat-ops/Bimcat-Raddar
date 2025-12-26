package com.bimcat.raddar.ble

import android.bluetooth.BluetoothAdapter
import android.bluetooth.BluetoothManager
import android.bluetooth.le.BluetoothLeScanner
import android.bluetooth.le.ScanCallback
import android.bluetooth.le.ScanResult
import android.content.Context
import android.content.pm.PackageManager

class AndroidBleScanner(
    private val context: Context
) : BleScanner {

    private val btManager: BluetoothManager? =
        context.getSystemService(BluetoothManager::class.java)

    private val adapter: BluetoothAdapter? = btManager?.adapter
    private var scanner: BluetoothLeScanner? = null

    private var callback: ScanCallback? = null

    override fun hasBle(): Boolean =
        context.packageManager.hasSystemFeature(PackageManager.FEATURE_BLUETOOTH_LE)

    override fun isBluetoothEnabled(): Boolean = adapter?.isEnabled == true

    override fun start(
        onResult: (BleDevice) -> Unit,
        onError: (String) -> Unit
    ) {
        if (!hasBle()) {
            onError("Este dispositivo no soporta BLE.")
            return
        }
        if (adapter == null) {
            onError("Bluetooth no disponible.")
            return
        }
        if (!isBluetoothEnabled()) {
            onError("Bluetooth está apagado.")
            return
        }

        scanner = adapter.bluetoothLeScanner
        if (scanner == null) {
            onError("No se pudo obtener el scanner BLE.")
            return
        }

        if (callback != null) return // ya escaneando

        callback = object : ScanCallback() {
            override fun onScanResult(callbackType: Int, result: ScanResult) {
                val d = result.device ?: return

                val deviceName = try {
                    if (androidx.core.app.ActivityCompat.checkSelfPermission(
                            context,
                            android.Manifest.permission.BLUETOOTH_CONNECT
                        ) == PackageManager.PERMISSION_GRANTED
                    ) {
                        d.name ?: "Unknown"
                    } else {
                        "Unknown"
                    }
                } catch (e: SecurityException) {
                    "Unknown"
                }

                onResult(
                    BleDevice(
                        address = d.address ?: "unknown",
                        name = deviceName,
                        rssi = result.rssi,
                        lastSeenMs = System.currentTimeMillis()
                    )
                )
            }


            override fun onScanFailed(errorCode: Int) {
                onError("Scan BLE falló: $errorCode")
            }
        }

        try {
            scanner?.startScan(callback)
        } catch (e: SecurityException) {
            onError("Faltan permisos Bluetooth/Ubicación (SecurityException).")
            stop()
        } catch (e: Exception) {
            onError("Error al iniciar escaneo: ${e.message ?: "desconocido"}")
            stop()
        }
    }

    override fun stop() {
        try {
            val cb = callback
            if (cb != null) {
                if (androidx.core.app.ActivityCompat.checkSelfPermission(
                        context,
                        android.Manifest.permission.BLUETOOTH_SCAN
                    ) == PackageManager.PERMISSION_GRANTED
                ) {
                    scanner?.stopScan(cb)
                }
            }
        } catch (e: SecurityException) {
            // Permiso denegado → ignorar o loguear
        } finally {
            callback = null
        }
    }

}

