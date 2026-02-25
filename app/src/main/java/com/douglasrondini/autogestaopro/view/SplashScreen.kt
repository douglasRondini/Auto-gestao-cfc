package com.douglasrondini.autogestaopro.view

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@Composable
fun SplashScreen(navCroller: NavController) {
    val progress = remember { Animatable(0f) }

    LaunchedEffect(Unit) {
        progress.animateTo(
            targetValue = 1f,
            animationSpec = tween(durationMillis = 3000, easing = LinearEasing)
        )
        navCroller.navigate("login") {
            popUpTo("splash") { this.inclusive = true }
        }
    }


    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFEC5B13)) // cor primária
    ) {
        // Elementos decorativos (círculos com blur)
        Box(
            modifier = Modifier
                .size(200.dp)
                .offset(x = (-50).dp, y = (-50).dp)
                .background(Color.White.copy(alpha = 0.2f), shape = CircleShape)
                .blur(50.dp)
        )
        Box(
            modifier = Modifier
                .size(200.dp)
                .offset(x = 250.dp, y = 600.dp)
                .background(Color.Black.copy(alpha = 0.1f), shape = CircleShape)
                .blur(50.dp)
        )

        // Conteúdo central
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Logo (ícone dentro de um círculo escuro)
            Box(
                modifier = Modifier
                    .background(Color(0xFF221610), shape = RoundedCornerShape(24.dp))
                    .padding(24.dp),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Settings, // substitua pelo ícone desejado
                    contentDescription = "Logo",
                    tint = Color(0xFFEC5B13),
                    modifier = Modifier.size(80.dp)
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Nome do app
            Text(
                text = "AutoGestão Pro",
                fontSize = 36.sp,
                fontWeight = FontWeight.ExtraBold,
                color = Color(0xFF221610)
            )

            Text(
                text = "Gestão Inteligente para Autoescolas",
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium,
                color = Color(0xFF221610).copy(alpha = 0.8f)
            )
        }

        // Rodapé com barra de progresso
        Column(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 48.dp, start = 24.dp, end = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Barra de carregamento
            Box(
                modifier = Modifier
                    .fillMaxWidth(0.6f)
                    .height(6.dp)
                    .background(Color(0xFF221610).copy(alpha = 0.2f), RoundedCornerShape(50))
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth(progress.value) // porcentagem carregada
                        .fillMaxHeight()
                        .background(Color(0xFF221610), RoundedCornerShape(50))
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = "Inicializando sistema...",
                fontSize = 12.sp,
                fontWeight = FontWeight.SemiBold,
                color = Color(0xFF221610).copy(alpha = 0.7f)
            )
        }
    }
}