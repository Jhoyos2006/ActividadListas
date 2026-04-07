package com.example.usodelistas

// Actividad para registrar nuevos productos con formulario interactivo
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.usodelistas.model.Producto
import com.example.usodelistas.model.TipoProducto
import com.example.usodelistas.ui.theme.UsoDeListasTheme
import com.example.usodelistas.ui.viewmodel.ProductosViewModel
import androidx.compose.ui.platform.LocalContext
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.Icons

@OptIn(ExperimentalMaterial3Api::class)
class RegistroProductoActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            UsoDeListasTheme {
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    topBar = {
                        TopAppBar(
                            title = { Text(stringResource(R.string.registro_productos)) },
                            navigationIcon = {
                                IconButton(onClick = { finish() }) {
                                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Regresar")
                                }
                            }
                        )
                    }
                ) { innerPadding ->
                    PantallaRegistro(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
private fun PantallaRegistro(modifier: Modifier = Modifier) {
    // Estados para los campos del formulario
    var nombre by remember { mutableStateOf("") }
    var precioTexto by remember { mutableStateOf("") }
    var tipoSeleccionado by remember { mutableStateOf(TipoProducto.TECNOLOGIA) }
    var errorPrecio by remember { mutableStateOf(false) }
    var errorNombre by remember { mutableStateOf(false) }
    val viewModel: ProductosViewModel = viewModel()
    val context = LocalContext.current

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(24.dp)
    ) {
        OutlinedTextField(
            value = nombre,
            onValueChange = {
                nombre = it
                errorNombre = false
            },
            label = { Text(stringResource(R.string.nombre_producto)) },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            isError = errorNombre,
            supportingText = {
                if (errorNombre) {
                    Text(stringResource(R.string.error_nombre))
                }
            }
        )
        Spacer(modifier = Modifier.height(16.dp))
        OutlinedTextField(
            value = precioTexto,
            onValueChange = {
                precioTexto = it
                errorPrecio = false
            },
            label = { Text(stringResource(R.string.precio)) },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            isError = errorPrecio,
            supportingText = {
                if (errorPrecio) {
                    Text(stringResource(R.string.error_precio))
                }
            }
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = stringResource(R.string.tipo_producto),
            style = MaterialTheme.typography.labelLarge
        )
        Spacer(modifier = Modifier.height(8.dp))
        Column(Modifier.selectableGroup()) {
            TipoProducto.entries.forEach { tipo ->
                Row(
                    Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .selectable(
                            selected = tipo == tipoSeleccionado,
                            onClick = { tipoSeleccionado = tipo },
                            role = Role.RadioButton
                        )
                        .padding(horizontal = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    RadioButton(
                        selected = tipo == tipoSeleccionado,
                        onClick = null,
                        colors = RadioButtonDefaults.colors()
                    )
                    Text(
                        text = tipo.etiqueta,
                        style = MaterialTheme.typography.bodyLarge,
                        modifier = Modifier.padding(start = 8.dp)
                    )
                }
            }
        }
        Spacer(modifier = Modifier.height(24.dp))
        Button(
            onClick = {
                // Validar y registrar el producto
                val precio = precioTexto.replace(',', '.').toDoubleOrNull()
                if (nombre.isBlank() || precio == null || precio < 0) {
                    errorNombre = nombre.isBlank()
                    errorPrecio = precio == null || precio < 0
                    return@Button
                }
                viewModel.agregarProducto(
                    Producto(
                        nombre = nombre.trim(),
                        precio = precio,
                        tipo = tipoSeleccionado
                    )
                )
                Toast.makeText(context, "Producto registrado", Toast.LENGTH_SHORT).show()
                // Limpiar campos después de registrar
                nombre = ""
                precioTexto = ""
                tipoSeleccionado = TipoProducto.TECNOLOGIA
                errorPrecio = false
                errorNombre = false
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(stringResource(R.string.registrar))
        }
    }
}
