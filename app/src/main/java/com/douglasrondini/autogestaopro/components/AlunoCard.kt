package com.douglasrondini.autogestaopro.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.douglasrondini.autogestaopro.model.Aluno

@Composable
fun AlunoCard(
    aluno: Aluno,
    onReprovar: () -> Unit,
    onAprovar: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    Text(aluno.nome, fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Color(0xFF1E293B))
                    Text(aluno.data, fontSize = 14.sp, color = Color.Gray)
                }
                StatusChip(aluno.statusState)
            }

            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                ActionChip(
                    "REPROVADO", Color(0xFFDC2626),
                    onClick = {aluno.statusState = "Reprovado"}
                    )
                ActionChip(
                    "APROVADO", Color(0xFF16A34A),
                    onClick = { aluno.statusState = "Aprovado" }
                    )
            }
        }
    }
}
