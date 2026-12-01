package com.example.ta08_doodleapp

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.compose.material3.Slider
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.setValue
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.background
import androidx.compose.material3.Button


@Composable
fun ToolPanel(
    brushSize: Float,
    onSizeChange: (Float) -> Unit,
    onColorChange: (Color) -> Unit,
) {
    var red by remember { mutableFloatStateOf(0f) }
    var green by remember { mutableFloatStateOf(0f)}
    var blue by remember { mutableFloatStateOf(0f) }

    val selectedColor = Color(
        red = red,
        green = green,
        blue = blue
    )

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
    ) {
        Text("Brush Size: ${brushSize.toInt()}")

        Slider(
            value = brushSize,
            onValueChange = onSizeChange,
            valueRange = 1f..50f
        )

        Text("Red: ${(red * 255).toInt()}")

        Slider(
            value = red,
            onValueChange = { red = it },
            valueRange = 0f..1f
        )
        Text("Green: ${(green * 255).toInt()}")

        Slider(
            value = green,
            onValueChange = { green = it },
            valueRange = 0f..1f
        )
        Text("Blue: ${(blue * 255).toInt()}")

        Slider(
            value = blue,
            onValueChange = { blue = it },
            valueRange = 0f..1f
        )

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp)
                .background(selectedColor)
        )

        Button(onClick = { onColorChange(selectedColor) }) {
            Text("Select Color")
        }
    }
}