package com.douglasrondini.autogestaopro.model

import android.graphics.Color

data class AlunoCardData(
    val nome: String,
    val atividade: String,
    val status: String,
    val statusColor: Color,
    val instrutor: String,
    val horario: String
)
