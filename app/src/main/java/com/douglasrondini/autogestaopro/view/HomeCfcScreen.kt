package com.douglasrondini.autogestaopro.view

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.douglasrondini.autogestaopro.components.BottomNavigationBar
import com.douglasrondini.autogestaopro.components.CardCircleMetric
import com.douglasrondini.autogestaopro.components.CardMetric
import com.douglasrondini.autogestaopro.components.InstructorCard
import com.douglasrondini.autogestaopro.components.InstructorList
import com.douglasrondini.autogestaopro.components.QuickActionsSection
import com.douglasrondini.autogestaopro.components.SectionTitle
import com.douglasrondini.autogestaopro.model.Instructor
import com.douglasrondini.autogestaopro.ui.theme.AutoGestaoProTheme
import com.douglasrondini.autogestaopro.ui.theme.primary

@Composable
fun HomeCfcScreen(navController: NavController) {

    val sampleInstructors = listOf(
        Instructor("Douglas Felipe", 124, 22),
        Instructor("Rodrigo Silva", 98, 15),
        Instructor("Luan Silva", 84, 31),
        Instructor("Gabriella", 98, 15),
        Instructor("Ney Pink", 98, 15),
        Instructor("Bartolino", 98, 15),
    )
    Scaffold(
        bottomBar = {
            BottomNavigationBar(navController) // seu composable de navegação inferior
        }
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(Color(0xFFF8FAFC))
                .padding(16.dp)
        ) {
            // Cabeçalho
            Text(
                text = "Olá, Mendes",
                style = MaterialTheme.typography.headlineMedium.copy(
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF0F172A)
                )
            )
            Text(
                text = "Visão geral do desempenho da sua autoescola.",
                style = MaterialTheme.typography.bodyMedium.copy(
                    color = Color(0xFF64748B)
                )
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Cards de métricas
            Box(
                modifier = Modifier
                    .fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    CardMetric(
                        title = "Total de Provas",
                        value = "342",
                        variation = "+12%",
                        modifier = Modifier.weight(1f)
                    )
                    CardCircleMetric(
                        title = "Taxa Aprovação",
                        value = "80%",
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Lista de instrutores
            SectionTitle("Desempenho por Instrutor")
            InstructorList(instructors = sampleInstructors)

            Spacer(modifier = Modifier.height(24.dp))

            // Gerenciamento rápido
            QuickActionsSection(
                onNovoInstrutorClick = {
                    navController.navigate("registroInstrutor")
                },
                onHistoricoClick = { }
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Botão principal
            Button(
                onClick = { /* ação de gerar relatório */ },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFF25C19)),
                shape = RoundedCornerShape(16.dp)
            ) {
                Text("GERAR RELATÓRIO PDF", color = Color.White, fontWeight = FontWeight.Bold)
            }


        }

    }

}


@Preview(showBackground = true)
@Composable
fun PreviewHome() {
    AutoGestaoProTheme {
        val navController = rememberNavController()
        HomeCfcScreen(navController)
    }
}