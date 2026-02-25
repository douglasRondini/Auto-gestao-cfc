package com.douglasrondini.autogestaopro.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.douglasrondini.autogestaopro.model.Instructor

@Composable
fun InstructorList(instructors: List<Instructor>) {

    LazyColumn(
        modifier = Modifier
            .fillMaxWidth()
            .height(300.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(instructors) { instructor  ->
            InstructorCard(
                name = instructor.name,
                aprovados = instructor.aprovados,
                reprovados = instructor.reprovados
            )
        }
    }

}
