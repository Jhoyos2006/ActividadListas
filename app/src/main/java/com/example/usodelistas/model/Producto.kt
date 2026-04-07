package com.example.usodelistas.model

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Checkroom
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.PhoneAndroid
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.ui.graphics.vector.ImageVector
import java.util.UUID

// Enum para los tipos de producto con etiqueta e ícono
enum class TipoProducto(val etiqueta: String, val icono: ImageVector) {
    TECNOLOGIA("Tecnología", Icons.Filled.PhoneAndroid),
    ROPA("Ropa", Icons.Filled.Checkroom),
    ALIMENTOS("Alimentos", Icons.Filled.Restaurant),
    HOGAR("Hogar", Icons.Filled.Home)
}

// Clase de datos para representar un producto
data class Producto(
    val id: String = UUID.randomUUID().toString(),
    val nombre: String,
    val precio: Double,
    val tipo: TipoProducto
)
