package org.example.project

import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.window.MenuBar
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

data class DrawnShape(val shape: ShapeType, val start: Offset, val end: Offset)

fun main() = application {
    val state = remember { MyWindowState("Lab2 Drawing App") }
    MyWindow(state)
}

@Composable
fun MyWindow(state: MyWindowState) = Window(
    onCloseRequest = { state.confirmClose() },
    title = state.title
) {
    MenuBar {
        Menu("Файл") {
            Item("Закрити", onClick = state::confirmClose)
        }
        Menu("Об'єкти") {
            val rectLabel = if (state.selectedShape == ShapeType.RECTANGLE) "Прямокутник ✔" else "Прямокутник"
            Item(rectLabel, onClick = { state.selectedShape = ShapeType.RECTANGLE })

            val ellipseLabel = if (state.selectedShape == ShapeType.ELLIPSE) "Еліпс ✔" else "Еліпс"
            Item(ellipseLabel, onClick = { state.selectedShape = ShapeType.ELLIPSE })

            val lineLabel = if (state.selectedShape == ShapeType.LINE) "Лінія ✔" else "Лінія"
            Item(lineLabel, onClick = { state.selectedShape = ShapeType.LINE })

            val dotLabel = if (state.selectedShape == ShapeType.DOT) "Крапка ✔" else "Крапка"
            Item(dotLabel, onClick = { state.selectedShape = ShapeType.DOT })
        }
        Menu("Довідка") {
            Item("Показати", onClick = { state.showHelpDialog = true })
        }
    }

    Box(
        Modifier
            .fillMaxSize()
            .background(Color(0xFFF0F0F0))
    ) {
        androidx.compose.foundation.Canvas(
            modifier = Modifier
                .fillMaxSize()
                .pointerInput(Unit) {
                    detectDragGestures(
                        onDragStart = { offset ->
                            if (state.selectedShape != ShapeType.DOT) state.startDrawing(offset)
                        },
                        onDrag = { change, _ ->
                            if (state.selectedShape != ShapeType.DOT) state.updateDrawing(change.position)
                        },
                        onDragEnd = { state.finishDrawing() }
                    )
                }
                .pointerInput(Unit) {
                    detectTapGestures { offset ->
                        if (state.selectedShape == ShapeType.DOT) {
                            state.addDot(offset)
                        }
                    }
                }
        ) {
            for (s in state.shapes) {
                drawShape(s.shape, s.start, s.end, Color.Black, Stroke(2f))
            }

            state.tempShape?.let { (shape, start, end) ->
                drawShape(shape, start, end, Color.Gray.copy(alpha = 0.5f), Stroke(2f), fill = false)
            }
        }

        if (state.showHelpDialog) {
            HelpDialog(onClose = { state.showHelpDialog = false })
        }
    }
}
