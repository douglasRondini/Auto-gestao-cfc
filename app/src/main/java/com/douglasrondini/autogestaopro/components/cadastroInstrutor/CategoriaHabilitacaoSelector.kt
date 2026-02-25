import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun CategoriaHabilitacaoSelector() {
    val categorias = listOf("A", "B", "AB", "C", "D", "E")
    var selected by remember { mutableStateOf("B") }

    Column {
        Text(
            "Categorias de Habilitação",
            fontWeight = FontWeight.SemiBold,
            color = Color(0xFF334155)
        )
        Spacer(modifier = Modifier.height(8.dp))

        // Primeira linha (3 itens)
        Row(
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            categorias.take(3).forEach { categoria ->
                CategoriaButton(categoria, selected) { selected = it }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Segunda linha (restante)
        Row(
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            categorias.drop(3).forEach { categoria ->
                CategoriaButton(categoria, selected) { selected = it }
            }
        }
    }
}

@Composable
fun CategoriaButton(
    categoria: String,
    selected: String,
    onClick: (String) -> Unit
) {
    val isSelected = categoria == selected
    OutlinedButton(
        onClick = { onClick(categoria) },
        colors = ButtonDefaults.outlinedButtonColors(
            containerColor = if (isSelected) Color(0xFFEC5B13) else Color.White,
            contentColor = if (isSelected) Color.White else Color(0xFF475569)
        ),
        border = BorderStroke(
            1.dp,
            if (isSelected) Color(0xFFEC5B13) else Color(0xFFE2E8F0)
        ),
        shape = RoundedCornerShape(8.dp)
    ) {
        Text(categoria, fontWeight = FontWeight.Bold)
    }
}
