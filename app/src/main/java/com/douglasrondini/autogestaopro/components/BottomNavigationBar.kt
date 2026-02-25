package com.douglasrondini.autogestaopro.components

import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Star
import androidx.navigation.NavController

@Composable
fun BottomNavigationBar(navController: NavController) {
    NavigationBar(containerColor = Color(0xFFF8F6F6)) {
        NavigationBarItem(
            selected = false,
            onClick = { /* navegação */ },
            icon = { Icon(Icons.Filled.Home, contentDescription = "Início") },
            label = { Text("Início") }
        )
        NavigationBarItem(
            selected = false,
            onClick = { /* navegação */ },
            icon = { Icon(Icons.Filled.Person, contentDescription = "Instrutores") },
            label = { Text("Instrutores") }
        )
        NavigationBarItem(
            selected = false,
            onClick = {
                navController.navigate("consultaAlunosCfc")
            },
            icon = { Icon(Icons.Filled.Star, contentDescription = "Alunos") },
            label = { Text("Alunos") }
        )
        NavigationBarItem(
            selected = false,
            onClick = { /* navegação */ },
            icon = { Icon(Icons.Filled.Settings, contentDescription = "Perfil") },
            label = { Text("Perfil") }
        )
    }
}
