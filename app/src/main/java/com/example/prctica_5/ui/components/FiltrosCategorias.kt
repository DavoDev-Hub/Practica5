package com.example.prctica_5.ui.components

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.prctica_5.model.Categoria

@Composable
fun FiltrosCategorias(
    seleccionada: Categoria?,
    onSeleccionar: (Categoria) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .horizontalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 10.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Categoria.entries.forEach { cat ->
            val activa = seleccionada == cat
            FilterChip(
                selected = activa,
                onClick = { onSeleccionar(cat) },
                label = { Text("${cat.emoji} ${cat.label}", fontSize = 12.sp) },
                colors = FilterChipDefaults.filterChipColors(
                    selectedContainerColor = cat.color.copy(alpha = 0.2f),
                    selectedLabelColor = cat.color
                ),
                border = FilterChipDefaults.filterChipBorder(
                    enabled = true,
                    selected = activa,
                    borderColor = cat.color.copy(alpha = 0.4f),
                    selectedBorderColor = cat.color
                )
            )
        }
    }
}