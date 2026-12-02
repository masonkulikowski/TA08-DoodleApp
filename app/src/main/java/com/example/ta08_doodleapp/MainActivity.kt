package com.example.ta08_doodleapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp
import com.example.ta08_doodleapp.ui.theme.TA08DoodleAppTheme
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TA08DoodleAppTheme {
                val snackbarHostState = remember { SnackbarHostState() }
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    snackbarHost = { SnackbarHost(snackbarHostState) }
                ) { innerPadding ->
                    DoodleApp(
                        modifier = Modifier.padding(innerPadding),
                        snackbarHostState = snackbarHostState
                    )
                }
            }
        }
    }
}

@Composable
fun DoodleApp(
    modifier: Modifier = Modifier,
    snackbarHostState: SnackbarHostState = remember { SnackbarHostState() }
) {
    var brushSize by remember { mutableFloatStateOf(8f) }
    var brushColor by remember { mutableStateOf(Color.Black) }
    val strokes = remember { mutableStateListOf<DrawingPen>() }
    var canvasSize by remember { mutableStateOf(IntSize.Zero) }

    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val saveLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.CreateDocument("image/png")
    ) { uri ->
        if (uri == null || canvasSize == IntSize.Zero || strokes.isEmpty()) return@rememberLauncherForActivityResult
        val bitmap = renderDrawing(strokes.toList(), canvasSize)
        scope.launch {
            val saved = savePng(context, bitmap, uri)
            val message = if (saved) "Drawing saved" else "Couldn't save drawing"
            snackbarHostState.showSnackbar(message)
        }
    }

    Column(modifier = modifier.fillMaxSize()) {
        ToolPanel(
            brushSize = brushSize,
            brushColor = brushColor,
            onSizeChange = { brushSize = it },
            onColorChange = { brushColor = it },
            onClearCanvas = { strokes.clear() },
            onSave = {
                val stamp = SimpleDateFormat("yyyyMMdd_HHmmss", Locale.US).format(Date())
                saveLauncher.launch("doodle_$stamp.png")
            },
            canSave = strokes.isNotEmpty(),
        )

        HorizontalDivider(thickness = 2.dp, color = Color.Black)

        DrawingPanel(
            modifier = Modifier.weight(1f),
            strokes = strokes,
            brushColor = brushColor,
            brushSize = brushSize,
            onStrokeComplete = { strokes.add(it) },
            onSizeChanged = { canvasSize = it }
        )
    }
}

@Preview(showBackground = true)
@Composable
fun DoodleAppPreview() {
    TA08DoodleAppTheme {
        DoodleApp()
    }
}
