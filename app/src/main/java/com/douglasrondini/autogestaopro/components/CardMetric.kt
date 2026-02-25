package com.douglasrondini.autogestaopro.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun CardMetric(title: String, value: String, variation: String, modifier: Modifier) {
    Card(
        shape = RoundedCornerShape(16.dp),
        modifier = modifier
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(variation, color = Color(0xFFEA580C), fontWeight = FontWeight.Bold)
            Text(title.uppercase(), color = Color(0xFF64748B), fontSize = 12.sp)
            Text(value, color = Color(0xFF0F172A), fontSize = 30.sp, fontWeight = FontWeight.Bold)
        }
    }
}
