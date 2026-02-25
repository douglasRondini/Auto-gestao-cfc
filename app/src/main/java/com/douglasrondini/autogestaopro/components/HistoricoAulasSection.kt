package com.douglasrondini.autogestaopro.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun HistoricoAulasSection() {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Histórico de Aulas Avulsas", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = Color(0xFF0F172A))
        AulaCard("Moto (Honda CB)", "15/10/2023 • 14:00 - 15:00", "PLACA: ABC-1234", "Sessão validada")
        AulaCard("Carro (Fiat Argo)", "18/10/2023 • 09:00 - 10:00", "PLACA: XYZ-9876", "Sessão validada")
    }
}

@Composable
fun AulaCard(veiculo: String, horario: String, placa: String, status: String) {
    Card(
        shape = RoundedCornerShape(12.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(veiculo, fontWeight = FontWeight.Bold, fontSize = 14.sp, color = Color(0xFF0F172A))
            Text(horario, fontSize = 12.sp, color = Color(0xFF64748B))
            Spacer(modifier = Modifier.height(8.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Text(placa, fontSize = 10.sp, fontWeight = FontWeight.Bold, color = Color(0xFF475569))
                Text(status, fontSize = 10.sp, fontWeight = FontWeight.Bold, color = Color(0xFFEC5B13))
            }
        }
    }
}
