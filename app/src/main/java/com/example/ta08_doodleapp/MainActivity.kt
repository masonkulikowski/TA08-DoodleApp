package com.example.ta08_doodleapp

import androidx.compose.ui.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.ta08_doodleapp.ui.theme.TA08DoodleAppTheme
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.HorizontalDivider
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TA08DoodleAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    DoodleApp(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun DoodleApp(modifier: Modifier = Modifier) {
    var brushSize by remember { mutableFloatStateOf(8f) }
    var brushColor by remember { mutableStateOf(Color.Black) }

    val strokes = remember { mutableStateListOf<DrawingPen>() }

    Column(modifier = modifier.fillMaxSize()) {
        ToolPanel(
            brushSize = brushSize,
            brushColor = brushColor,
            onSizeChange = { brushSize = it },
            onColorChange = { brushColor = it },
            onClearCanvas = { strokes.clear() },
        )

        HorizontalDivider(thickness = 2.dp, color = Color.Black)

        DrawingPanel(
            modifier = Modifier.weight(1f),
            strokes = strokes,
            brushColor = brushColor,
            brushSize = brushSize,
            onStrokeComplete = { strokes.add(it)}
        )

    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    TA08DoodleAppTheme {
        DoodleApp()
    }
}