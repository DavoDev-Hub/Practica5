package com.example.prctica_5.ui.dialogs

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.prctica_5.model.Categoria
import com.example.prctica_5.model.Producto

private val VerdeMkt   = Color(0xFF2E7D32)
private val TextoPrin  = Color(0xFF1A1A2E)
private val Rojo       = Color(0xFFE53935)
private val Superficie = Color(0xFFFFFFFF)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProductoDialog(
    titulo: String,
    productoExistente: Producto? = null,
    onConfirmar: (String, Categoria, Double) -> Unit,
    onCancelar: () -> Unit
) {
    var nombre    by remember { mutableStateOf(productoExistente?.nombre ?: "") }
    var precioStr by remember {
        mutableStateOf(
            if (productoExistente != null) String.format("%.2f", productoExistente.precio) else ""
        )
    }
    var categoria by remember {
        mutableStateOf(productoExistente?.categoria ?: Categoria.ABARROTES)
    }
    var expandido by remember { mutableStateOf(false) }

    val nombreError = nombre.isBlank()
    val precioError = precioStr.toDoubleOrNull()?.let { it <= 0 } ?: true

    Dialog(onDismissRequest = onCancelar) {
        Card(
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = Superficie),
            modifier = Modifier
                .fillMaxWidth()
                .shadow(12.dp, RoundedCornerShape(24.dp))
        ) {
            Column(modifier = Modifier.padding(24.dp)) {
                // Encabezado
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(42.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(VerdeMkt.copy(alpha = 0.1f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            if (productoExistente == null) Icons.Default.Add
                            else Icons.Default.Edit,
                            contentDescription = null,
                            tint = VerdeMkt,
                            modifier = Modifier.size(22.dp)
                        )
                    }
                    Spacer(Modifier.width(12.dp))
                    Text(titulo, fontWeight = FontWeight.Bold,
                        fontSize = 20.sp, color = TextoPrin)
                }

                Spacer(Modifier.height(20.dp))

                // Campo: Nombre
                OutlinedTextField(
                    value = nombre,
                    onValueChange = { nombre = it },
                    label = { Text("Nombre del producto") },
                    leadingIcon = {
                        Text("📦", fontSize = 18.sp,
                            modifier = Modifier.padding(start = 4.dp))
                    },
                    isError = nombreError && nombre.isNotEmpty(),
                    supportingText = {
                        if (nombreError && nombre.isNotEmpty())
                            Text("El nombre no puede estar vacío",
                                color = Rojo, fontSize = 11.sp)
                    },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = VerdeMkt,
                        focusedLabelColor = VerdeMkt
                    )
                )

                Spacer(Modifier.height(12.dp))

                // Campo: Categoría (Dropdown)
                ExposedDropdownMenuBox(
                    expanded = expandido,
                    onExpandedChange = { expandido = !expandido }
                ) {
                    OutlinedTextField(
                        value = "${categoria.emoji}  ${categoria.label}",
                        onValueChange = {},
                        readOnly = true,
                        label = { Text("Categoría") },
                        trailingIcon = {
                            ExposedDropdownMenuDefaults.TrailingIcon(expanded = expandido)
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .menuAnchor(),
                        shape = RoundedCornerShape(14.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = VerdeMkt,
                            focusedLabelColor = VerdeMkt
                        )
                    )
                    ExposedDropdownMenu(
                        expanded = expandido,
                        onDismissRequest = { expandido = false },
                        modifier = Modifier.background(Superficie)
                    ) {
                        Categoria.entries.forEach { cat ->
                            DropdownMenuItem(
                                text = {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Box(
                                            modifier = Modifier
                                                .size(32.dp)
                                                .clip(RoundedCornerShape(8.dp))
                                                .background(cat.color.copy(alpha = 0.15f)),
                                            contentAlignment = Alignment.Center
                                        ) { Text(cat.emoji, fontSize = 16.sp) }
                                        Spacer(Modifier.width(10.dp))
                                        Text(cat.label, fontSize = 14.sp)
                                    }
                                },
                                onClick = {
                                    categoria = cat
                                    expandido = false
                                }
                            )
                        }
                    }
                }

                Spacer(Modifier.height(12.dp))

                // Campo: Precio
                OutlinedTextField(
                    value = precioStr,
                    onValueChange = { precioStr = it.replace(",", ".") },
                    label = { Text("Precio (MXN)") },
                    leadingIcon = {
                        Text("$", fontSize = 16.sp, fontWeight = FontWeight.Bold,
                            color = VerdeMkt, modifier = Modifier.padding(start = 4.dp))
                    },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                    isError = precioError && precioStr.isNotEmpty(),
                    supportingText = {
                        if (precioError && precioStr.isNotEmpty())
                            Text("Ingresa un precio válido mayor a 0",
                                color = Rojo, fontSize = 11.sp)
                    },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = VerdeMkt,
                        focusedLabelColor = VerdeMkt
                    )
                )

                Spacer(Modifier.height(24.dp))

                // Botones
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    OutlinedButton(
                        onClick = onCancelar,
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(14.dp)
                    ) { Text("Cancelar") }

                    Button(
                        onClick = {
                            val precio = precioStr.toDoubleOrNull()
                            if (!nombreError && precio != null && precio > 0) {
                                onConfirmar(nombre.trim(), categoria, precio)
                            }
                        },
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(14.dp),
                        enabled = !nombreError && !precioError
                                && nombre.isNotEmpty() && precioStr.isNotEmpty(),
                        colors = ButtonDefaults.buttonColors(containerColor = VerdeMkt),
                        elevation = ButtonDefaults.buttonElevation(4.dp)
                    ) {
                        Icon(
                            if (productoExistente == null) Icons.Default.Add
                            else Icons.Default.Check,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(Modifier.width(6.dp))
                        Text(
                            if (productoExistente == null) "Agregar" else "Guardar",
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }
    }
}