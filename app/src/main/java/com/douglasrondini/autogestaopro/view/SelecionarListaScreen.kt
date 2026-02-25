package com.douglasrondini.autogestaopro.view

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.douglasrondini.autogestaopro.components.SelectionCard
import com.douglasrondini.autogestaopro.ui.theme.primary


fun popBackStateHome(navController: NavController) {
    if (!navController.popBackStack()) {
        navController.navigate("homeInstrutor")
    }
}



@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SelecionarListaScreen(navController: NavController) {

    BackHandler {
        popBackStateHome(navController)
    }

    Scaffold(
        modifier = Modifier.fillMaxWidth(),
        topBar = {
            TopAppBar(
                title = { Text("Selecionar lista") },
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
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFF8F6F6))
                .padding(innerPadding)
        ) {
            Spacer(modifier = Modifier.height(24.dp))
            //layout todo
            Layout(navController)

        }

    }
}

@Composable
fun Layout( navController: NavController

) {

    Column(
        modifier = Modifier
            .fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center

    ) {
        Text("O que deseja gerenciar?", fontSize = 22.sp, fontWeight = FontWeight.Bold)
        Text(
            "Escolha uma das listas abaixo para começar o seu trabalho.",
            fontSize = 14.sp,
            color = Color.Gray,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .padding(start = 16.dp, end = 16.dp)
                .fillMaxWidth()

        )
    }

    Spacer(modifier = Modifier.height(24.dp))

    //cards de seleção
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
    ) {

        SelectionCard(
            title = "Lista de Alunos (Provas)",
            description = "Gerencie alunos agendados para exames oficiais e avaliações finais.",
            icon = Icons.Default.Person,
            onClick = {
                navController.navigate("listaProva")
            }
        )

        Spacer(modifier = Modifier.height(16.dp))

        SelectionCard(
            title = "Lista de Aulas Avulsas",
            description = "Controle presenças e horários de aulas práticas individuais e extras.",
            icon = Icons.Default.Person,
            onClick = {
                navController.navigate("listaAulas")
            }
        )

        Spacer(modifier = Modifier.height(24.dp))

        Row(
            modifier = Modifier
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.Center
        ) {
            Text(
                "Precisa de ajuda com as listas? ",
                fontSize = 12.sp,
                color = Color.Gray
            )
            Text(
                "Contate o suporte",
                fontSize = 12.sp,
                color = primary
            )
        }


    }


}
