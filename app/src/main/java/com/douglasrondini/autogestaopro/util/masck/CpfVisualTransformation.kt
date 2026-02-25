package com.douglasrondini.autogestaopro.util.masck


import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.input.OffsetMapping
import androidx.compose.ui.text.input.TransformedText
import androidx.compose.ui.text.input.VisualTransformation

// Classe que aplica a máscara de CPF
class CpfVisualTransformation : VisualTransformation {
    override fun filter(text: AnnotatedString): TransformedText {
        val trimmed = text.text.take(11) // máximo 11 dígitos
        val out = StringBuilder()

        for (i in trimmed.indices) {
            out.append(trimmed[i])
            when (i) {
                2, 5 -> out.append(".")
                8 -> out.append("-")
            }
        }

        val cpfFormatted = out.toString()

        val offsetMapping = object : OffsetMapping {
            override fun originalToTransformed(offset: Int): Int {
                return when {
                    offset <= 2 -> offset
                    offset <= 5 -> offset + 1
                    offset <= 8 -> offset + 2
                    offset <= 11 -> offset + 3
                    else -> cpfFormatted.length
                }
            }

            override fun transformedToOriginal(offset: Int): Int {
                return when {
                    offset <= 3 -> offset
                    offset <= 7 -> offset - 1
                    offset <= 11 -> offset - 2
                    offset <= 14 -> offset - 3
                    else -> 11
                }
            }
        }

        return TransformedText(AnnotatedString(cpfFormatted), offsetMapping)
    }
}
