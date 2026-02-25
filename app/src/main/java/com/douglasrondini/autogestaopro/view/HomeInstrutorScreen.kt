package com.douglasrondini.autogestaopro.view

import androidx.activity.compose.BackHandler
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
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Create
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.douglasrondini.autogestaopro.components.ActionCard
import com.douglasrondini.autogestaopro.components.ActivityItem


@Composable
fun HomeInstrutorScreen(navController: NavController) {

    BackHandler {
        navController.popBackStack()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF8FAFC))
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        Spacer(modifier = Modifier.height(16.dp))

        // Header
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text("Bom dia,", fontSize = 14.sp, color = Color.Gray)
                Text("Instrutor Douglas", fontSize = 22.sp, fontWeight = FontWeight.Bold)
            }
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .background(Color(0xFFFFD700).copy(alpha = 0.2f), CircleShape)
                    .border(2.dp, Color(0xFFFFD700), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Default.Person, contentDescription = null, tint = Color(0xFF334155))
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Campo de busca
        OutlinedTextField(
            value = "",
            onValueChange = {},
            placeholder = { Text("Buscar aluno ou data...") },
            leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp)
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Grid de ações
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                ActionCard(
                    icon = Icons.Default.Person,
                    title = "Cadastrar Aluno",
                    color = Color(0xFF2563EB),
                    onClick = {
                        navController.navigate("agendarProva")
                    }
                )
            }
            item {
                ActionCard(
                    icon = Icons.Default.List,
                    title = "Lista de Alunos",
                    color = Color(0xFFFFD700),
                    onClick = {
                        navController.navigate("selecionarLista") {
                        }
                    }
                )
            }
            item {
                ActionCard(
                    icon = Icons.Default.Star,
                    title = "Resultados",
                    color = Color(0xFF22C55E),
                    onClick = {
                        navController.navigate("resultadoProva")

                    }
                )
            }
            item {
                ActionCard(
                    icon = Icons.Default.Create,
                    title = "Aulas Avulsas",
                    color = Color(0xFFFF9800),
                    onClick = {
                        navController.navigate("registroAulaAvulsa") {
                        }

                    }
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Atividade recente
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Atividade Recente", fontSize = 18.sp, fontWeight = FontWeight.Bold)
            Text("Ver tudo", color = Color(0xFFFFD700), fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
        }

        Spacer(modifier = Modifier.height(12.dp))

        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            ActivityItem(
                name = "Douglas Felipe",
                status = "Aprovado • 27/10/2025",
                icon = Icons.Default.Person,
                color = Color(0xFF22C55E)
            )
            ActivityItem(
                name = "Luan Silva",
                status = "Reprovado • 27/10/2025",
                icon = Icons.Default.Person,
                color = Color(0xFFEF4444)
            )
        }
    }
}