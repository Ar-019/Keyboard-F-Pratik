package tutorial.ar019.keyboardf

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.BoxScopeInstance.align
// import androidx.compose.foundation.layout.BoxScopeInstance.align
import androidx.compose.material3.*
import androidx.compose.material3.Scaffold
import androidx.compose.material3.TextField
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.*
import androidx.compose.ui.text.font.*
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.*
import tutorial.ar019.keyboardf.ui.theme.KeyboardTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Android 15 and later draw the app under the status and navigation bars. This picks bar
        // icons that stay readable, and safeDrawingPadding keeps the content clear of the bars.
        enableEdgeToEdge()
        setContent {
            KeyboardTheme(dynamicColor = false) {
             Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                          Deneme(modifier = Modifier.padding(innerPadding))
                          Text("kkk aaa kkk aaa kkk aaa - kk aaa kka aak kka aka kak - aaa kkk aaa kkk aa kkk aak kka aak kak aka",
                              contentAlignment = Alignment.Center,
                          )
           }
        }
    }
}
}


@Composable
fun Deneme(modifier: Modifier = Modifier) {
    var test by rememberSaveable { mutableStateOf("") }
    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.CenterStart
    ) {
    TextField(
        value = test,
        onValueChange = { test = it },
    )
    }
 }

// Press the Preview button in the editor toolbar to render these through the Compose interpreter.
// showBackground gives them the white an app window has; without it the text sits on the canvas.

// @Preview(showSystemUi = true)
// @Composable
// fun CardPreview() {
//    var test by rememberSaveable { mutableStateOf("") }
//    Deneme() 

