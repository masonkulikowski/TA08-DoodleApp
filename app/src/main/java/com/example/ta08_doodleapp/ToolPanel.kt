package com.example.ta08_doodleapp

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.Icon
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val ToolPanelBackground = Color(0xFFE6D2B5)
private val PanelTextColor = Color(0xFF3B2A1A)

private val PanelTextStyle = TextStyle(
    fontFamily = FontFamily.SansSerif,
    fontWeight = FontWeight.Medium,
    fontSize = 17.sp,
    lineHeight = 24.sp,
    letterSpacing = 0.25.sp
)

private val PanelSmallTextStyle = PanelTextStyle.copy(
    fontWeight = FontWeight.Normal,
    fontSize = 13.sp,
    lineHeight = 18.sp
)

@Composable
fun ToolPanel(
    brushSize: Float,
    brushColor: Color,
    onSizeChange: (Float) -> Unit,
    onColorChange: (Color) -> Unit,
    onClearCanvas: () -> Unit,
    onSave: () -> Unit,
    canSave: Boolean,
) {
    var red by remember { mutableFloatStateOf(0f) }
    var green by remember { mutableFloatStateOf(0f) }
    var blue by remember { mutableFloatStateOf(0f) }
    var colorMenuOpen by remember { mutableStateOf(false) }

    val selectedColor = Color(red = red, green = green, blue = blue)

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(ToolPanelBackground)
            .padding(16.dp),
    ) {
        Text("Brush Size", style = PanelTextStyle, color = PanelTextColor)

        Row(verticalAlignment = Alignment.CenterVertically) {
            Slider(
                value = brushSize,
                onValueChange = onSizeChange,
                valueRange = 1f..50f,
                modifier = Modifier.weight(1f)
            )
            Spacer(Modifier.width(12.dp))
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                BrushSquigglePreview(brushSize = brushSize, color = brushColor)
                Text("${brushSize.toInt()} px", style = PanelSmallTextStyle, color = PanelTextColor)
            }
        }

        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            itemVerticalAlignment = Alignment.CenterVertically
        ) {
            Box {
                PanelButton(onClick = { colorMenuOpen = true }) {
                    Box(
                        modifier = Modifier
                            .size(20.dp)
                            .background(selectedColor, CircleShape)
                            .border(1.dp, Color.DarkGray, CircleShape)
                    )
                    Spacer(Modifier.width(8.dp))
                    Text("Color", style = PanelTextStyle)
                }

                DropdownMenu(
                    expanded = colorMenuOpen,
                    onDismissRequest = { colorMenuOpen = false },
                    modifier = Modifier.width(280.dp)
                ) {
                    Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)) {
                        ColorChannelSlider("Red", red) { red = it }
                        ColorChannelSlider("Green", green) { green = it }
                        ColorChannelSlider("Blue", blue) { blue = it }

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
                            horizontalArrangement = Arrangement.End
                        ) {
                            Button(onClick = {
                                onColorChange(selectedColor)
                                colorMenuOpen = false
                            }) {
                                Text("Select Color", style = PanelTextStyle)
                            }
                        }
                    }
                }
            }

            PanelButton(onClick = onClearCanvas) {
                Text("Clear Canvas", style = PanelTextStyle)
            }

            PanelButton(onClick = onSave, enabled = canSave) {
                Icon(
                    painter = painterResource(R.drawable.ic_download),
                    contentDescription = "Save drawing as PNG",
                    modifier = Modifier.size(24.dp)
                )
            }
        }
    }
}

@Composable
private fun PanelButton(
    onClick: () -> Unit,
    enabled: Boolean = true,
    content: @Composable RowScope.() -> Unit
) {
    OutlinedButton(
        onClick = onClick,
        enabled = enabled,
        border = BorderStroke(1.dp, if (enabled) Color.Black else Color.LightGray),
        colors = ButtonDefaults.outlinedButtonColors(
            containerColor = Color.White,
            contentColor = PanelTextColor,
            disabledContainerColor = Color.White.copy(alpha = 0.6f),
            disabledContentColor = Color.LightGray
        ),
        content = content
    )
}

@Composable
private fun ColorChannelSlider(label: String, value: Float, onValueChange: (Float) -> Unit) {
    Text("$label: ${(value * 255).toInt()}", style = PanelTextStyle, color = PanelTextColor)
    Slider(value = value, onValueChange = onValueChange, valueRange = 0f..1f)
}

@Composable
private fun BrushSquigglePreview(brushSize: Float, color: Color) {
    val shape = RoundedCornerShape(8.dp)
    Canvas(
        modifier = Modifier
            .size(width = 100.dp, height = 56.dp)
            .clip(shape)
            .background(Color.White)
            .border(1.dp, Color.DarkGray, shape)
    ) {
        val inset = brushSize / 2f + 4f
        val length = (size.width - 2 * inset).coerceAtLeast(0f)
        val mid = size.height / 2f
        val amp = (size.height / 2f - inset).coerceAtLeast(0f)

        val path = Path().apply {
            moveTo(inset, mid)
            cubicTo(
                inset + length / 6f, mid - amp,
                inset + length / 3f, mid - amp,
                inset + length / 2f, mid
            )
            cubicTo(
                inset + 2 * length / 3f, mid + amp,
                inset + 5 * length / 6f, mid + amp,
                inset + length, mid
            )
        }
        drawPath(
            path = path,
            color = color,
            style = Stroke(width = brushSize, cap = StrokeCap.Round, join = StrokeJoin.Round)
        )
    }
}
