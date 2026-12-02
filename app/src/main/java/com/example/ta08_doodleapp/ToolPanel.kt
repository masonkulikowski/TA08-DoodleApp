package com.example.ta08_doodleapp

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val ToolPanelBackground = Color(0xFFE6D2B5)

@Composable
fun ToolPanel(
    brushSize: Float,
    onSizeChange: (Float) -> Unit,
    onColorChange: (Color) -> Unit,
) {
    var red by remember { mutableFloatStateOf(0f) }
    var green by remember { mutableFloatStateOf(0f) }
    var blue by remember { mutableFloatStateOf(0f) }
    var colorMenuOpen by remember { mutableStateOf(false) }

    val selectedColor = Color(
        red = red,
        green = green,
        blue = blue
    )

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(ToolPanelBackground)
            .padding(16.dp),
    ) {
        Text("Brush Size: ${brushSize.toInt()}")

        Slider(
            value = brushSize,
            onValueChange = onSizeChange,
            valueRange = 1f..50f
        )

        Box {
            OutlinedButton(onClick = { colorMenuOpen = true }) {
                Box(
                    modifier = Modifier
                        .size(20.dp)
                        .background(selectedColor, CircleShape)
                        .border(1.dp, Color.DarkGray, CircleShape)
                )
                Spacer(Modifier.width(8.dp))
                Text("Color")
            }

            DropdownMenu(
                expanded = colorMenuOpen,
                onDismissRequest = { colorMenuOpen = false },
                modifier = Modifier.width(280.dp)
            ) {
                Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)) {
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
                            .height(40.dp)
                            .background(selectedColor)
                            .border(1.dp, Color.DarkGray)
                    )

                    Spacer(Modifier.height(8.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.End,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Button(onClick = {
                            onColorChange(selectedColor)
                            colorMenuOpen = false
                        }) {
                            Text("Select Color")
                        }
                    }
                }
            }
        }
    }
}
