package com.example.usodelistas.ui.viewmodel

import androidx.lifecycle.ViewModel
import com.example.usodelistas.data.RepositorioProductos
import com.example.usodelistas.model.Producto
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

// ViewModel para gestionar el estado de la lista de productos
class ProductosViewModel : ViewModel() {
    // Flujo de estado para la lista de productos
    private val _productos = MutableStateFlow<List<Producto>>(RepositorioProductos.obtenerTodos())
    val productos: StateFlow<List<Producto>> = _productos.asStateFlow()

    // Función para agregar un nuevo producto
    fun agregarProducto(producto: Producto) {
        RepositorioProductos.agregar(producto)
        _productos.value = RepositorioProductos.obtenerTodos()
    }

    // Función para refrescar la lista de productos
    fun refrescarProductos() {
        _productos.value = RepositorioProductos.obtenerTodos()
    }
}
