package org.example.project

import androidx.compose.runtime.*
import androidx.compose.ui.geometry.Offset

class MyWindowState(val title: String) {
    var selectedShape by mutableStateOf<ShapeType?>(null)
    var tempShape by mutableStateOf<Triple<ShapeType, Offset, Offset>?>(null)
    var showHelpDialog by mutableStateOf(false)

    var shapes = mutableStateListOf<DrawnShape>()

    fun startDrawing(offset: Offset) {
        selectedShape?.let { tempShape = Triple(it, offset, offset) }
    }

    fun updateDrawing(offset: Offset) {
        tempShape?.let { (shape, start, _) -> tempShape = Triple(shape, start, offset) }
    }

    fun finishDrawing() {
        tempShape?.let { shapes.add(DrawnShape(it.first, it.second, it.third)) }
        tempShape = null
        println(shapes)
    }

    fun addDot(offset: Offset) {
        shapes.add(DrawnShape(ShapeType.DOT, offset, offset))
        println(shapes)
    }

    fun confirmClose(): Nothing = kotlin.system.exitProcess(0)
}
