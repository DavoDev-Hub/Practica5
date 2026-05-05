package com.example.prctica_5.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.prctica_5.model.Categoria
import com.example.prctica_5.model.Producto
import com.example.prctica_5.ui.components.FiltrosCategorias
import com.example.prctica_5.ui.components.ProductoCard
import com.example.prctica_5.ui.dialogs.ProductoDialog

private val Crema    = Color(0xFFFFF8F0)
private val VerdeMkt = Color(0xFF2E7D32)
private val TextoPrin = Color(0xFF1A1A2E)
private val TextoSec  = Color(0xFF6B6B80)
private val Rojo      = Color(0xFFE53935)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SupermercadoScreen() {
    var productos by remember {
        mutableStateOf(
            listOf(
                Producto(1, "Manzana Gala",      Categoria.FRUTAS_VERDURAS, 32.50),
                Producto(2, "Leche entera 1L",   Categoria.LACTEOS,          24.00),
                Producto(3, "Pechuga de pollo",  Categoria.CARNES,           89.90),
                Producto(4, "Pan de caja Bimbo", Categoria.PANADERIA,        38.00),
                Producto(5, "Refresco Cola 2L",  Categoria.BEBIDAS,          29.50),
            )
        )
    }
    var nextId by remember { mutableStateOf(6) }

    // Control de diálogos
    var mostrarCrear     by remember { mutableStateOf(false) }
    var productoEditar   by remember { mutableStateOf<Producto?>(null) }
    var productoEliminar by remember { mutableStateOf<Producto?>(null) }

    // Filtro
    var categoriaFiltro by remember { mutableStateOf<Categoria?>(null) }

    val productosMostrados = if (categoriaFiltro == null) productos
    else productos.filter { it.categoria == categoriaFiltro }

    Scaffold(
        containerColor = Crema,
        topBar = {
            TopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = VerdeMkt,
                    titleContentColor = Color.White
                ),
                title = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text("🛒", fontSize = 22.sp)
                        Spacer(Modifier.width(8.dp))
                        Column {
                            Text(
                                "Mi Supermercado",
                                fontWeight = FontWeight.Bold,
                                fontSize = 18.sp,
                                color = Color.White
                            )
                            Text(
                                "${productos.size} producto${if (productos.size != 1) "s" else ""}",
                                fontSize = 11.sp,
                                color = Color.White.copy(alpha = 0.8f)
                            )
                        }
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { mostrarCrear = true },
                containerColor = VerdeMkt,
                contentColor = Color.White,
                shape = CircleShape,
                modifier = Modifier.shadow(8.dp, CircleShape)
            ) {
                Icon(Icons.Default.Add, contentDescription = "Agregar producto",
                    modifier = Modifier.size(28.dp))
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            FiltrosCategorias(
                seleccionada = categoriaFiltro,
                onSeleccionar = { cat ->
                    categoriaFiltro = if (categoriaFiltro == cat) null else cat
                }
            )

            if (productosMostrados.isEmpty()) {
                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("🧺", fontSize = 56.sp)
                        Spacer(Modifier.height(12.dp))
                        Text("Sin productos", fontWeight = FontWeight.Bold,
                            fontSize = 18.sp, color = TextoPrin)
                        Text(
                            if (categoriaFiltro != null) "en esta categoría"
                            else "Agrega el primero con el botón +",
                            color = TextoSec, fontSize = 14.sp
                        )
                    }
                }
            } else {
                LazyColumn(
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                    modifier = Modifier.fillMaxSize()
                ) {
                    items(productosMostrados, key = { it.id }) { producto ->
                        ProductoCard(
                            producto = producto,
                            onEditar  = { productoEditar = producto },
                            onEliminar = { productoEliminar = producto }
                        )
                    }
                    item { Spacer(Modifier.height(72.dp)) }
                }
            }
        }
    }

    // ── Diálogo Crear ────────────────────────────────────────────────────────
    if (mostrarCrear) {
        ProductoDialog(
            titulo = "Nuevo producto",
            onConfirmar = { nombre, cat, precio ->
                productos = productos + Producto(nextId++, nombre, cat, precio)
                mostrarCrear = false
            },
            onCancelar = { mostrarCrear = false }
        )
    }

    // ── Diálogo Editar ───────────────────────────────────────────────────────
    productoEditar?.let { p ->
        ProductoDialog(
            titulo = "Editar producto",
            productoExistente = p,
            onConfirmar = { nombre, cat, precio ->
                productos = productos.map {
                    if (it.id == p.id) it.copy(nombre = nombre, categoria = cat, precio = precio)
                    else it
                }
                productoEditar = null
            },
            onCancelar = { productoEditar = null }
        )
    }

    // ── Diálogo Eliminar ─────────────────────────────────────────────────────
    productoEliminar?.let { p ->
        AlertDialog(
            onDismissRequest = { productoEliminar = null },
            icon = { Text("🗑️", fontSize = 32.sp) },
            title = { Text("¿Eliminar producto?",
                fontWeight = FontWeight.Bold, color = TextoPrin) },
            text  = { Text("Se eliminará \"${p.nombre}\" de la lista.",
                color = TextoSec) },
            confirmButton = {
                Button(
                    onClick = {
                        productos = productos.filter { it.id != p.id }
                        productoEliminar = null
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Rojo)
                ) { Text("Eliminar", color = Color.White) }
            },
            dismissButton = {
                OutlinedButton(onClick = { productoEliminar = null }) {
                    Text("Cancelar")
                }
            }
        )
    }
}