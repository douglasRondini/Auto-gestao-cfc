package com.douglasrondini.autogestaopro.view

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.rememberNavController
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import com.douglasrondini.autogestaopro.model.Aluno
import com.douglasrondini.autogestaopro.components.AlunoCard





@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ResultadoProvaScreen(navController: androidx.navigation.NavController) {
    var search by remember { mutableStateOf("") }

    // Lista mock para testes
    val alunosMock = remember {
        mutableStateListOf(
            Aluno("Douglas Felipe", "27/10/2025", "Pendente"),
            Aluno("Ailson Souza", "27/10/2025", "Confirmado"),
            Aluno("Rodrigo Almeida", "27/10/2025", "Pendente"),
            Aluno("Luan Silva", "27/10/2025", "Confirmado")
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Resultado da Prova") },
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
                .background(Color(0xFFF9FAFB))
                .padding(innerPadding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            OutlinedTextField(
                value = search,
                onValueChange = { search = it },
                placeholder = { Text("Pesquisar por nome ou data...") },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp)
            )

            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                items(alunosMock.filter {
                    it.nome.contains(search, ignoreCase = true) || it.data.contains(search)
                }) { aluno ->
                    AlunoCard(
                        aluno = aluno,
                        onReprovar = { aluno.status = "Reprovado"},
                        onAprovar = {aluno.status = "Aprovado"}
                        )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewResultadoProva() {
    val navController = rememberNavController()
    ResultadoProvaScreen(navController)
}
