package tutorial.ar019.keyboardf

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.*
import androidx.compose.ui.res.*
import androidx.compose.ui.text.font.*
import androidx.compose.ui.unit.*
import androidx.compose.ui.unit.dp
// import kotlin.random.Random
import	android.util.Log
import androidx.compose.foundation.clickable
import androidx.compose.ui.input.key.onKeyEvent
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import tutorial.ar019.keyboardf.ui.theme.KeyboardTheme
import tutorial.ar019.keyboardf.*

class MainMenu() : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Android 15 and later draw the app under the status and navigation bars. This picks bar
        // icons that stay readable, and safeDrawingPadding keeps the content clear of the bars.
        enableEdgeToEdge()
        setContent {
            // var levelstringconvert = (level[levelnumber])
            KeyboardTheme(dynamicColor = true) {
                val baglam = LocalContext.current
                val intent = Intent(baglam, MainActivity::class.java)
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Column(modifier = Modifier
                       .safeDrawingPadding()
                       .padding(48.dp)   
                       .fillMaxSize(),
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.CenterHorizontally, ) {
                        MainMenus(onClick = {
                                baglam.startActivity(intent)
                                Toasted()
                                Log.d("Deneme", "Mesaj")
                            }
                            

                        )
                    }
                }
            }
        }
    }
}

@Composable
fun MainMenus(onClick: () -> Unit) {
    val baglam = LocalContext.current
    val intent = Intent(baglam, MainActivity::class.java)
    Column(modifier = Modifier.clickable { baglam.startActivity(intent) }) {  
    Button(onClick = { onClick() } ) {
        Text("F klavye")
      }
    }
}
