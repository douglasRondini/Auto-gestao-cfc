package com.douglasrondini.autogestaopro.view


import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.douglasrondini.autogestaopro.components.HistoricoAulasSection
import com.douglasrondini.autogestaopro.components.ResultadosProvasSection
import com.douglasrondini.autogestaopro.R
import com.douglasrondini.autogestaopro.ui.theme.AutoGestaoProTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetalhesAlunoScreen(
    navController: NavController,
    alunoNome: String,
    cpf: String,
    matricula: String
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Detalhes do Aluno - Gestão", fontWeight = FontWeight.Bold) },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.White,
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
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState())
                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Foto do aluno com status
            Box(contentAlignment = Alignment.BottomEnd) {
                Image(
                    painter = painterResource(id = R.drawable.perfil), // substitua pela foto real
                    contentDescription = "Foto do aluno",
                    modifier = Modifier
                        .size(112.dp)
                        .clip(CircleShape)
                        .border(4.dp, Color(0x33EC5B13), CircleShape)
                )
                Box(
                    modifier = Modifier
                        .size(24.dp)
                        .background(Color(0xFF22C55E), CircleShape)
                        .border(2.dp, Color.White, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Default.Check, contentDescription = "Ativo", tint = Color.White)
                }
            }

            // Dados do aluno
            Text(alunoNome, fontSize = 24.sp, fontWeight = FontWeight.Bold, color = Color(0xFF0F172A))
            Text("CPF: $cpf", color = Color(0xFF64748B))
            Text("Renach: $matricula", color = Color(0xFF94A3B8), fontWeight = FontWeight.SemiBold)

            // Botões de ação
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(
                    onClick = { /* ação de mensagem */ },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFEC5B13)),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text("Mensagem", color = Color.White, fontWeight = FontWeight.Bold)
                }
                OutlinedButton(onClick = { /* ação extra */ }, shape = RoundedCornerShape(8.dp)) {
                    Text("Ligar")
                }
            }

            // Seções adicionais
            ResultadosProvasSection()
            HistoricoAulasSection()
        }
    }

}

