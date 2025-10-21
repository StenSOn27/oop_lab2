package org.example.project

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke

enum class ShapeType {
    RECTANGLE, ELLIPSE, LINE, DOT
}

fun DrawScope.drawShape(
    shape: ShapeType,
    start: Offset,
    end: Offset,
    color: Color,
    stroke: Stroke,
    fill: Boolean = true
) {
    when (shape) {
        ShapeType.RECTANGLE -> {
            if (fill) {
                drawRect(
                    color = Color(0xFFADD8E6), // блакитна заливка
                    topLeft = Offset(minOf(start.x, end.x), minOf(start.y, end.y)),
                    size = Size(
                        kotlin.math.abs(end.x - start.x),
                        kotlin.math.abs(end.y - start.y)
                    )
                )
            }
            drawRect(
                color = Color.Black,
                topLeft = Offset(minOf(start.x, end.x), minOf(start.y, end.y)),
                size = Size(
                    kotlin.math.abs(end.x - start.x),
                    kotlin.math.abs(end.y - start.y)
                ),
                style = stroke
            )
        }
        ShapeType.ELLIPSE -> {
            val centerX = start.x
            val centerY = start.y
            val radiusX = kotlin.math.abs(end.x - start.x)
            val radiusY = kotlin.math.abs(end.y - start.y)

            drawOval(
                color = Color(0xFF000000),
                topLeft = Offset(centerX - radiusX, centerY - radiusY),
                size = Size(radiusX * 2, radiusY * 2),
                style = stroke
            )
        }
        ShapeType.LINE -> drawLine(color, start, end, strokeWidth = stroke.width)
        ShapeType.DOT -> drawCircle(color, radius = 4f, center = start)
    }
}
