package com.example.prctica_5.model

import androidx.compose.ui.graphics.Color

enum class Categoria(val label: String, val emoji: String, val color: Color) {
    FRUTAS_VERDURAS("Frutas y verduras",   "🥦", Color(0xFF4CAF50)),
    CARNES         ("Carnes",              "🥩", Color(0xFFE53935)),
    PESCADOS_MARISCOS("Pescados y mariscos","🐟", Color(0xFF1E88E5)),
    LACTEOS        ("Lácteos",             "🧀", Color(0xFFFDD835)),
    PANADERIA      ("Panadería",           "🍞", Color(0xFFFF8F00)),
    BEBIDAS        ("Bebidas",             "🧃", Color(0xFF8E24AA)),
    ABARROTES      ("Abarrotes",           "🛒", Color(0xFF00897B)),
    LIMPIEZA       ("Limpieza",            "🧹", Color(0xFF039BE5));
}

data class Producto(
    val id: Int,
    val nombre: String,
    val categoria: Categoria,
    val precio: Double
)