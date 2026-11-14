package tutorial.ar019.keyboardf

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.runtime.*
import androidx.compose.material3.TextField
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
// import androidx.compose.runtime.setValueimport
import tutorial.ar019.keyboardf.ui.theme.KeyboardTheme 

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Android 15 and later draw the app under the status and navigation bars. This picks bar
        // icons that stay readable, and safeDrawingPadding keeps the content clear of the bars.
        enableEdgeToEdge()
        setContent {
        KeyboardTheme {
            Deneme()
           }
        }
    }
}

@Composable
fun Deneme() {
    var test by rememberSaveable { mutableStateOf("") }
    TextField(
        value = test,
        onValueChange = { test = it },
    )
}

// Press the Preview button in the editor toolbar to render these through the Compose interpreter.
// showBackground gives them the white an app window has; without it the text sits on the canvas.

@Preview(showSystemUi = true)
@Composable
fun CardPreview() {
    var test by rememberSaveable { mutableStateOf("") }
    Deneme()
}

