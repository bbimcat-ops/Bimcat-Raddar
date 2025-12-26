package com.bimcat.raddar

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.lifecycleScope
import com.bimcat.raddar.ui.navigation.BimcatApp
import com.bimcat.raddar.ui.theme.BimcatRaddarTheme
import com.bimcat.raddar.data.supabase.SupabaseClientProvider
import kotlinx.coroutines.launch
import io.github.jan.supabase.postgrest.postgrest
import kotlinx.serialization.Serializable

// 👇 Modelo de datos para tu tabla profiles
@Serializable
data class Profile(
    val id: String,
    val display_name: String,
    val handle: String,
    val email: String? = null,
    val country: String? = null,
    val city: String? = null
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        // 🚀 Probar conexión con Supabase al iniciar
        lifecycleScope.launch {
            try {
                val result: List<Profile> = SupabaseClientProvider.client.postgrest["profiles"]
                    .select {
                        limit(1)   // 👈 trae solo un registro
                    }
                    .decodeList() // 👈 convierte el resultado a tu modelo

                // Imprimir datos reales en Logcat
                result.forEach { profile ->
                    println("✅ Perfil: ID=${profile.id}, Nombre=${profile.display_name}, Handle=${profile.handle}, Email=${profile.email}")
                }
            } catch (e: Exception) {
                println("❌ Error al conectar con Supabase: ${e.message}")
            }
        }

        // Tu UI Compose sigue igual
        setContent {
            BimcatRaddarTheme {
                BimcatApp()
            }
        }
    }
}
