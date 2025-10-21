package org.example.project

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun HelpDialog(onClose: () -> Unit) {
    val scrollState = rememberScrollState()

    AlertDialog(
        onDismissRequest = onClose,
        title = { Text("Довідка") },
        text = {
            Text(
                """
                Програма дозволяє малювати геометричні фігури на полотні.
                
                Меню:
                Файл – закрити програму
                Об'єкти – вибір фігури: Прямокутник, Еліпс, Лінія, Крапка (галочка показує поточний тип)
                Довідка – показує це вікно
                
                Малювання:
                Прямокутник: вводиться по двом протилежним кутам, чорний контур з блакитною заливкою
                Еліпс: вводиться від центру до одного з кутів, чорний контур без заливки
                Лінія: перетягуванням миші, чорний контур
                Крапка: одиночним кліком, чорна
                
                Гумовий слід: чорний контур без заливки під час перетягування миші
                """.trimIndent(),
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(max = 300.dp)
                    .verticalScroll(scrollState)
            )
        },
        confirmButton = {
            TextButton(onClick = onClose) {
                Text("OK")
            }
        }
    )
}
