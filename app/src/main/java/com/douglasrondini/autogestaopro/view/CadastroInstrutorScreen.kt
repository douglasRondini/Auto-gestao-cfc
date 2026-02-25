package com.douglasrondini.autogestaopro.view

import CategoriaHabilitacaoSelector
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.autofill.ContentType
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.douglasrondini.autogestaopro.R
import com.douglasrondini.autogestaopro.components.BottomNavigationBar
import com.douglasrondini.autogestaopro.components.cadastroInstrutor.FormField
import com.douglasrondini.autogestaopro.components.cadastroInstrutor.IntroCard
import com.douglasrondini.autogestaopro.ui.theme.AutoGestaoProTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CadastroInstrutorScreen(navController: NavController) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Cadastrar Instrutor", fontWeight = FontWeight.Bold) },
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
        },

    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .padding(16.dp)
                .fillMaxSize()
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            Image(
                painter = painterResource(id = R.drawable.instrutor),
                contentDescription = "Novo Registro",
                contentScale = ContentScale.FillWidth,
                modifier = Modifier.fillMaxWidth()
            )
            IntroCard() // card introdutório

            FormField(label = "Nome Completo", placeholder = "Ex: João da Silva")
            FormField(label = "CPF", placeholder = "000.000.000-00")
            FormField(label = "E-mail", placeholder = "instrutor@email.com")
            FormField(label = "Senha Temporária", placeholder = "••••••••", isPassword = true)

            Text(
                text = "* O instrutor deverá alterar esta senha no primeiro acesso.",
                fontSize = 12.sp,
                color = Color(0xFF64748B)
            )

            CategoriaHabilitacaoSelector() // seletor de categorias

            Button(
                onClick = { /* ação de cadastro */ },
                modifier = Modifier.fillMaxSize(),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFEC5B13)),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text("Cadastrar Instrutor", color = Color.White, fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewCadstro() {
    AutoGestaoProTheme {
        val navController = rememberNavController()
        CadastroInstrutorScreen(navController)
    }
}
