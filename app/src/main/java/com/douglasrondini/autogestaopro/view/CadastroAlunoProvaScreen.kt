package com.douglasrondini.autogestaopro.view


import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Snackbar
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.douglasrondini.autogestaopro.util.masck.CpfVisualTransformation

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CadastroAlunoProvaScreen(navController: NavController) {
    var nome by remember { mutableStateOf("") }
    var dataProva by remember { mutableStateOf("") }
    var cpf by remember { mutableStateOf("") }
    var tipoExame by remember { mutableStateOf("1ª Vez") }
    var categoria by remember { mutableStateOf("Carro") }
    var showSuccess by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Cadastrar Aluno") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Voltar")
                    }
                }
            )
        },
        snackbarHost = {
            if (showSuccess) {
                Snackbar(
                    modifier = Modifier.padding(16.dp),
                    action = {
                        TextButton(onClick = { showSuccess = false }) {
                            Text("OK", color = Color.White)
                        }
                    }
                ) {
                    Text("Aluno cadastrado com sucesso!")
                }
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFF8FAFC))
                .padding(innerPadding)
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            // Nome completo
            OutlinedTextField(
                value = nome,
                onValueChange = { nome = it },
                label = { Text("Nome Completo") },
                placeholder = { Text("Digite o nome e sobrenome") },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp)
            )
            // cpf
            OutlinedTextField(
                value = cpf,
                onValueChange = { if (it.length <= 11) cpf = it.filter { char -> char.isDigit() } },
                label = { Text("CPF do Aluno") },
                placeholder = { Text("Digite o CPF do Aluno") },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                visualTransformation = CpfVisualTransformation()
            )

            // Data da prova
            OutlinedTextField(
                value = dataProva,
                onValueChange = { dataProva = it },
                label = { Text("Data da Prova") },
                placeholder = { Text("dd/mm/yyyy") },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp)
            )

            // Tipo de exame
            Text(
                "Tipo de Exame",
                fontSize = 12.sp,
                fontWeight = FontWeight.SemiBold,
                color = Color.Gray
            )
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                SelectableChip("1ª Vez", tipoExame == "1ª Vez") { tipoExame = "1ª Vez" }
                SelectableChip("Reteste", tipoExame == "Reteste") { tipoExame = "Reteste" }
            }

            // Categoria da prova
            Text(
                "Categoria da Prova",
                fontSize = 12.sp,
                fontWeight = FontWeight.SemiBold,
                color = Color.Gray
            )
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                SelectableChip("Carro", categoria == "Carro") { categoria = "Carro" }
                SelectableChip("Moto", categoria == "Moto") { categoria = "Moto" }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Botão cadastrar
            Button(
                onClick = {
                    // Aqui você pode salvar no banco ou chamar API
                    showSuccess = true
                },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFEC5B13)),
                shape = RoundedCornerShape(16.dp)
            ) {
                Text("Cadastrar Aluno", fontWeight = FontWeight.Bold, color = Color.White)
            }
        }
    }
}

@Composable
fun SelectableChip(label: String, selected: Boolean, onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .background(
                if (selected) Color(0xFFEC5B13).copy(alpha = 0.1f) else Color.White,
                RoundedCornerShape(16.dp)
            )
            .border(
                width = 2.dp,
                color = if (selected) Color(0xFFEC5B13) else Color(0xFFE2E8F0),
                shape = RoundedCornerShape(16.dp)
            )
            .clickable { onClick() }
            .padding(horizontal = 24.dp, vertical = 12.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            label,
            color = if (selected) Color(0xFFEC5B13) else Color(0xFF475569),
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium
        )
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewCadastroAlunoProva() {
    val navController = rememberNavController()
    CadastroAlunoProvaScreen (navController)
}
