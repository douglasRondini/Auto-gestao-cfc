package com.douglasrondini.autogestaopro.model

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

data class Aluno(
    val nome: String,
    val data: String,
    var status: String
) {
    var statusState by mutableStateOf(status)
}