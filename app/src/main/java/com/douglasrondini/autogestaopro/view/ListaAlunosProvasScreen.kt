package com.douglasrondini.autogestaopro.view


import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.douglasrondini.autogestaopro.components.FilterChip

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListaAlunosProvasScreen(navController: NavController) {
    val alunos = listOf(
        AlunoProva("Carlos Alberto", "Carro", "20/11/2023", "Pendente"),
        AlunoProva("Ana Paula Lima", "Moto", "21/11/2023", "Pendente"),
        AlunoProva("Ricardo Mendes", "Carro", "22/11/2023", "Pendente"),
        AlunoProva("Marcos Vinicius", "Carro", "18/11/2023", "Concluído")
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Lista de Alunos (Provas)") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Voltar")
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFF8F6F6))
                .padding(innerPadding)
        ) {
            // Campo de busca
            OutlinedTextField(
                value = "",
                onValueChange = {},
                placeholder = { Text("Buscar por nome ou CPF...") },
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                shape = RoundedCornerShape(12.dp)
            )

            // Filtros
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                FilterChip("Todos", selected = true)
                FilterChip("Carro", selected = false)
                FilterChip("Moto", selected = false)
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Título + contador
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Alunos agendados", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                Text("${alunos.size} resultados", fontSize = 12.sp, color = Color.Gray)
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Lista
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(alunos) { aluno ->
                    AlunoProvaCard(aluno)
                }
            }
        }
    }
}

data class AlunoProva(
    val nome: String,
    val veiculo: String,
    val dataProva: String,
    val status: String
)

@Composable
fun AlunoProvaCard(aluno: AlunoProva) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Foto/placeholder
            Box(
                modifier = Modifier
                    .size(56.dp)
                    .background(Color(0xFFEC5B13).copy(alpha = 0.1f), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = aluno.nome.split(" ").map { it.first() }.joinToString(""),
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFFEC5B13)
                )
            }

            Column(modifier = Modifier.weight(1f)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(aluno.nome, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                    Text(
                        aluno.veiculo,
                        color = if (aluno.veiculo == "Carro") Color(0xFFEC5B13) else Color(
                            0xFF3B82F6
                        ),
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
                Text("Prova agendada: ${aluno.dataProva}", fontSize = 14.sp, color = Color.Gray)
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(12.dp)
                            .background(
                                when (aluno.status) {
                                    "Concluído" -> Color(0xFF22C55E)
                                    else -> Color(0xFFEC5B13)
                                },
                                CircleShape
                            )
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        aluno.status,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Medium,
                        color = when (aluno.status) {
                            "Concluído" -> Color(0xFF22C55E)
                            else -> Color(0xFFEC5B13)
                        }
                    )
                }
            }
        }
    }
}

