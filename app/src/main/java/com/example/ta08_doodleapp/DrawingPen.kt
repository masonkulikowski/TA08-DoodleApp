package com.example.ta08_doodleapp

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color

data class DrawingPen(
    val points: List<Offset>,
    val color: Color,
    val width: Float
)
