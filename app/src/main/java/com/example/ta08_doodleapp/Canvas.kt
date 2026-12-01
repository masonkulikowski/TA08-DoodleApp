package com.example.ta08_doodleapp

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.remember
import androidx.compose.ui.geometry.Offset
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.input.pointer.pointerInput

@Composable
fun DrawingPanel(
    modifier: Modifier = Modifier,
    strokes: List<DrawingPen>,
    brushColor: Color,
    brushSize: Float,
    onStrokeComplete: (DrawingPen) -> Unit
) {
    val currentPoints = remember { mutableStateListOf<Offset>() }

    Canvas(
        modifier = modifier
            .fillMaxSize()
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
                        onStrokeComplete(
                            DrawingPen(
                                currentPoints.toList(),
                                brushColor,
                                brushSize
                            )
                        )
                        currentPoints.clear()
                    },
                    onDragCancel = {
                        currentPoints.clear()
                    }
                )
            }
    ) {
        strokes.forEach { stroke ->
            stroke.points.zipWithNext().forEach { (start, end) ->
                drawLine(
                    color = stroke.color,
                    start = start,
                    end = end,
                    strokeWidth = stroke.width,
                    cap = StrokeCap.Round
                )
            }
        }
        currentPoints.zipWithNext().forEach { (start, end) ->
            drawLine(
                color = brushColor,
                start = start,
                end = end,
                strokeWidth = brushSize,
                cap = StrokeCap.Round
            )
        }
    }
}

