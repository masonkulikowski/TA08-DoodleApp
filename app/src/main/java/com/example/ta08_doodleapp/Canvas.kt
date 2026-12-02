package com.example.ta08_doodleapp

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.unit.IntSize

@Composable
fun DrawingPanel(
    modifier: Modifier = Modifier,
    strokes: List<DrawingPen>,
    brushColor: Color,
    brushSize: Float,
    onStrokeComplete: (DrawingPen) -> Unit,
    onSizeChanged: (IntSize) -> Unit = {}
) {
    val currentPoints = remember { mutableStateListOf<Offset>() }

    Canvas(
        modifier = modifier
            .fillMaxSize()
            .onSizeChanged(onSizeChanged)
            .background(Color.White)
            .pointerInput(brushColor, brushSize) {
                detectDragGestures(
                    onDragStart = { offset ->
                        currentPoints.clear()
                        currentPoints.add(offset)
                    },
                    onDrag = { change, _ ->
                        currentPoints.add(change.position)
                        change.consume()
                    },
                    onDragEnd = {
                        onStrokeComplete(DrawingPen(currentPoints.toList(), brushColor, brushSize))
                        currentPoints.clear()
                    },
                    onDragCancel = { currentPoints.clear() }
                )
            }
    ) {
        strokes.forEach { drawStroke(it.points, it.color, it.width) }
        drawStroke(currentPoints, brushColor, brushSize)
    }
}

internal fun DrawScope.drawStroke(points: List<Offset>, color: Color, width: Float) {
    points.zipWithNext().forEach { (start, end) ->
        drawLine(
            color = color,
            start = start,
            end = end,
            strokeWidth = width,
            cap = StrokeCap.Round
        )
    }
}
