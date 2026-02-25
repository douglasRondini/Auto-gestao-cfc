package com.douglasrondini.autogestaopro.view

import androidx.activity.compose.BackHandler
import androidx.compose.material.icons.Icons
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.AddCircle
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Paint
import androidx.compose.ui.graphics.PaintingStyle
import androidx.compose.ui.graphics.PaintingStyle.Companion.Stroke
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController

@Composable
fun RegistroAulaAvulsaScreen(navController: NavController) {

    BackHandler {
        navController.popBackStack()
    }

    var selectedVehicle by remember { mutableStateOf<String?>(null) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF8F6F6))
            .padding(16.dp)
    ) {
        // TopAppBar simples
        Row(verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = { navController.popBackStack() }) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Voltar")
            }
            Text(
                text = "Registrar Aula Avulsa",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(start = 8.dp)
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Nome do Aluno
        OutlinedTextField(
            value = "",
            onValueChange = {},
            label = { Text("Nome do Aluno") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        // CPF do Aluno
        OutlinedTextField(
            value = "",
            onValueChange = {},
            label = { Text("CPF do Aluno") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Horário da Aula
        OutlinedTextField(
            value = "",
            onValueChange = {},
            label = { Text("Horário da Aula") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Tipo de Veículo (Tabela de seleção)
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            VehicleOption(
                title = "Carro",
                icon = Icons.Default.ArrowDropDown,
                isSelected = selectedVehicle == "carro",
                onClick = { selectedVehicle = "carro" },
                modifier = Modifier.weight(1f)
            )
            VehicleOption(
                title = "Moto",
                icon = Icons.Default.ArrowDropDown,
                isSelected = selectedVehicle == "moto",
                onClick = { selectedVehicle = "moto" },
                modifier = Modifier.weight(1f)
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Card com borda pontilhada para abrir câmera
        DashedCard(
            text = "Capturar Selfie do Aluno",
            onClick = {

            }
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Botão salvar
        Button(
            onClick = {
                navController.navigate("confirmaçãoAula")
            },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFEC5B13))
        ) {
            Icon(Icons.Default.AddCircle, contentDescription = null)
            Spacer(modifier = Modifier.width(8.dp))
            Text("Salvar Aula")
        }
    }
}

@Composable
fun VehicleOption(
    title: String,
    icon: ImageVector,
    isSelected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .height(60.dp)
            .background(
                if (isSelected) Color(0xFFEC5B13).copy(alpha = 0.2f) else Color.White,
                RoundedCornerShape(12.dp)
            )
            .border(
                width = 2.dp,
                color = if (isSelected) Color(0xFFEC5B13) else Color.Gray,
                shape = RoundedCornerShape(12.dp)
            )
            .clickable { onClick() },
        contentAlignment = Alignment.Center
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                icon,
                contentDescription = null,
                tint = if (isSelected) Color(0xFFEC5B13) else Color.Gray
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = title,
                fontWeight = FontWeight.Bold,
                color = if (isSelected) Color(0xFFEC5B13) else Color.Gray
            )
        }
    }
}

@Composable
fun DashedCard(text: String, onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(120.dp)
            .clickable { onClick() }
            .padding(2.dp) // espaço para desenhar a borda
            .drawBehind {
                val strokeWidth = 4.dp.toPx()
                val dashLength = 20.dp.toPx()
                val gapLength = 10.dp.toPx()
                val paint = Paint().apply {
                    color = Color(0xFFEC5B13).copy(alpha = 0.5f)
                    style = PaintingStyle.Stroke
                    this.strokeWidth = strokeWidth
                    pathEffect = PathEffect.dashPathEffect(floatArrayOf(dashLength, gapLength), 0f)
                }
                drawRoundRect(
                    color = Color(0xFFEC5B13).copy(alpha = 0.5f),
                    style = Stroke(width = strokeWidth, pathEffect = PathEffect.dashPathEffect(floatArrayOf(dashLength, gapLength), 0f)),
                    cornerRadius = CornerRadius(12.dp.toPx(), 12.dp.toPx())
                )
            },
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Icon(
                Icons.Default.Person,
                contentDescription = null,
                tint = Color(0xFFEC5B13),
                modifier = Modifier.size(40.dp)
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(text, fontWeight = FontWeight.Bold, color = Color(0xFFEC5B13))
        }
    }
}


@Preview
@Composable
private fun RegistroPreview() {
    val navController = rememberNavController()
    RegistroAulaAvulsaScreen(navController)
}
