package com.douglasrondini.autogestaopro.view

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.douglasrondini.autogestaopro.AlunoCardCfc
import com.douglasrondini.autogestaopro.components.BottomNavigationBar
import com.douglasrondini.autogestaopro.components.FilterChipCfc
import com.douglasrondini.autogestaopro.components.SummaryCard
import com.douglasrondini.autogestaopro.ui.theme.AutoGestaoProTheme

// Modelo de dados para alunos
data class AlunoCardData(
    val nome: String,
    val atividade: String,
    val status: String,
    val statusColor: Color,
    val instrutor: String,
    val horario: String
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ConsultaAlunosScreen(navController: NavController) {
    var selectedChip by remember { mutableStateOf("Today") }

    // Lista de exemplo
    val alunos = listOf(
        AlunoCardData("Marcos Silva", "EXAME • Categoria B (Moto)", "Approved", Color(0xFF15803D), "Ricardo Mendes", "Today, 09:30"),
        AlunoCardData("Juliana Oliveira", "AULA AVULSA • Categoria A (Carro)", "Completed", Color(0xFF1D4ED8), "Sarah Lima", "Today, 10:45"),
        AlunoCardData("Arthur Pereira", "EXAME • Categoria B (Carro)", "Failed", Color(0xFFB91C1C), "Ricardo Mendes", "Yesterday, 14:00"),
        AlunoCardData("João Pereira", "EXAME • Categoria B (Carro)", "Failed", Color(0xFFB91C1C), "Ricardo Mendes", "Yesterday, 14:00")
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Consulta de Alunos", fontWeight = FontWeight.Bold) },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFFF8F6F6),
                    titleContentColor = Color(0xFF0F172A)
                ),
                navigationIcon = {
                    IconButton(onClick = {
                        popBackStateHome(navController)
                    }) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Voltar"
                        )
                    }
                }
            )
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .padding(innerPadding)
                .padding(16.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Cards resumo
            item {
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    SummaryCard("Total Alunos", "245", Color(0xFF22C55E), modifier = Modifier.weight(1f))
                    SummaryCard("Aulas Avulsas", "56", Color(0xFFFACC15), modifier = Modifier.weight(1f))
                    SummaryCard("Retestes", "12", Color(0xFFEF4444), modifier = Modifier.weight(1f))
                }
            }

            // Campo de busca
            item {
                OutlinedTextField(
                    value = "",
                    onValueChange = {},
                    placeholder = { Text("Buscar aluno pelo nome ou CPF") },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp)
                )
            }

            // Filtros rápidos
            item {
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    FilterChipCfc("Today", selectedChip == "Today") { selectedChip = "Today" }
                    FilterChipCfc("Type: All", selectedChip == "Type: All") { selectedChip = "Type: All" }
                    FilterChipCfc("Instructor", selectedChip == "Instructor") { selectedChip = "Instructor" }
                }
            }

            // Título da lista
            item {
                Text("Lista de Alunos", fontWeight = FontWeight.Bold, color = Color(0xFF64748B))
            }

            // Lista de alunos
            items(alunos) { aluno ->
                AlunoCardCfc(
                    nome = aluno.nome,
                    atividade = aluno.atividade,
                    status = aluno.status,
                    statusColor = aluno.statusColor,
                    instrutor = aluno.instrutor,
                    horario = aluno.horario,
                    onClick = {
                        navController.navigate(
                            "detalhesAluno/${aluno.nome}/12345678900/#88291"
                        )
                    }
                )
            }

            // Botão de carregar mais
            item {
                Text(
                    "Load more records",
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF64748B),
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewAlunos() {
    AutoGestaoProTheme {
        val navController = rememberNavController()
        ConsultaAlunosScreen(navController)
    }
}
