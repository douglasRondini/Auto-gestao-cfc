package com.douglasrondini.autogestaopro.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun StatusChip(status: String) {
    val (bgColor, textColor) = when (status) {
        "Confirmado" -> Pair(Color(0xFFDCFCE7), Color(0xFF15803D)) // verde claro
        "Pendente" -> Pair(Color(0xFFF1F5F9), Color(0xFF64748B))   // cinza
        "Aprovado" -> Pair(Color(0xFFBBF7D0), Color(0xFF16A34A))   // verde forte
        "Reprovado" -> Pair(Color(0xFFFECACA), Color(0xFFDC2626))  // vermelho
        else -> Pair(Color(0xFFF1F5F9), Color(0xFF64748B))         // fallback
    }

    Box(
        modifier = Modifier
            .background(bgColor, RoundedCornerShape(50))
            .padding(horizontal = 12.dp, vertical = 4.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(status.uppercase(), fontSize = 10.sp, fontWeight = FontWeight.Bold, color = textColor)
    }
}
