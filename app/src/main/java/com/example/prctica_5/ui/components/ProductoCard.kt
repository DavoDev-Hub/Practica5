package com.example.prctica_5.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.prctica_5.model.Producto

private val VerdeMkt  = Color(0xFF2E7D32)
private val TextoPrin = Color(0xFF1A1A2E)
private val Rojo      = Color(0xFFE53935)
private val Superficie = Color(0xFFFFFFFF)

@Composable
fun ProductoCard(
    producto: Producto,
    onEditar: () -> Unit,
    onEliminar: () -> Unit
) {
    val cat = producto.categoria
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(3.dp, RoundedCornerShape(18.dp)),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = Superficie)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Ícono de categoría
            Box(
                modifier = Modifier
                    .size(52.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(cat.color.copy(alpha = 0.15f)),
                contentAlignment = Alignment.Center
            ) {
                Text(cat.emoji, fontSize = 26.sp)
            }

            Spacer(Modifier.width(14.dp))

            // Información
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = producto.nombre,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 16.sp,
                    color = TextoPrin,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(Modifier.height(3.dp))
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(6.dp))
                        .background(cat.color.copy(alpha = 0.12f))
                        .padding(horizontal = 7.dp, vertical = 2.dp)
                ) {
                    Text(cat.label, fontSize = 11.sp,
                        color = cat.color, fontWeight = FontWeight.Medium)
                }
                Spacer(Modifier.height(5.dp))
                Text(
                    text = "$${String.format("%.2f", producto.precio)}",
                    fontWeight = FontWeight.Bold,
                    fontSize = 17.sp,
                    color = VerdeMkt
                )
            }

            // Botones de acción
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                IconButton(
                    onClick = onEditar,
                    modifier = Modifier
                        .size(36.dp)
                        .clip(CircleShape)
                        .background(Color(0xFFE3F2FD))
                ) {
                    Icon(Icons.Default.Edit, contentDescription = "Editar",
                        tint = Color(0xFF1565C0), modifier = Modifier.size(18.dp))
                }
                Spacer(Modifier.height(6.dp))
                IconButton(
                    onClick = onEliminar,
                    modifier = Modifier
                        .size(36.dp)
                        .clip(CircleShape)
                        .background(Color(0xFFFFEBEE))
                ) {
                    Icon(Icons.Default.Delete, contentDescription = "Eliminar",
                        tint = Rojo, modifier = Modifier.size(18.dp))
                }
            }
        }
    }
}