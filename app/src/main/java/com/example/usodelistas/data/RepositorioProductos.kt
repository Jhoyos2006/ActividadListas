package com.example.usodelistas.data

import com.example.usodelistas.model.Producto

// Repositorio para manejar la lista de productos en memoria
object RepositorioProductos {
    private val productos = mutableListOf<Producto>()

    // Agregar un producto a la lista
    fun agregar(producto: Producto) {
        productos.add(producto)
    }

    // Obtener todos los productos
    fun obtenerTodos(): List<Producto> = productos.toList()
}
