package tutorial.ar019.keyboardf

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Arrangement.HorizontalOrVertical
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.*
import androidx.compose.ui.res.*
import androidx.compose.ui.text.font.*
import androidx.compose.ui.unit.*
import androidx.compose.ui.unit.dp
import tutorial.ar019.keyboardf.ui.theme.KeyboardTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Android 15 and later draw the app under the status and navigation bars. This picks bar
        // icons that stay readable, and safeDrawingPadding keeps the content clear of the bars.
        enableEdgeToEdge()
        setContent {
            var levelnumber by remember {mutableStateOf(0)}
            var level = arrayOf(
                "kkk aaa kkk aaa kkk aaa kk aaa kka aak kka aka kak aaa kkk aaa kkk aa kkk aak kka aak kak aka",
                "eee mmm ee mm mm ee em em me me eme mem eme me eme mmm eee eem mme eme mem mme eme em mm ee eme ee mm", 
                "Ford", 
                "Mazda",
                "Yukleniyor"
            )
            if (levelnumber > 3) {
                levelnumber--
            }
            if (levelnumber < 0) {
                levelnumber++
            }
            KeyboardTheme(dynamicColor = false) {
             Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
             Row() {   
                 TopAppBar()
                      Arrangement = Arrangement.Start,
                      Alignment.Vertical = Alignment.Top,
              }
            Column(modifier = Modifier
            .fillMaxSize()
            .padding(48.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,) {
                    Yazıyazma()
                    dugme(onClick = { levelnumber++ })
                    dugme2(onClick = { levelnumber-- })
                   Text(level[levelnumber])
             }
            }
           }
          }
         }
        }
        


@Composable
fun Yazıyazma() {
    var test by rememberSaveable { mutableStateOf("") }
    TextField(
        value = test,
        onValueChange = { test = it },
     )
    }
 
 @Composable
 fun dugme(onClick: () -> Unit) {
         TextButton(onClick = { onClick() },
    ) {
        Text("Level Change")
      }
     }
     
@Composable
fun dugme2(onClick: () -> Unit) {
         TextButton(onClick = { onClick() },
    ) {
        Text("Level Change --")
      }
     }

@OptIn(ExperimentalMaterial3Api::class)
// @Preview
@Composable
fun TopAppBar() {
    Scaffold(
        topBar = {
            TopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.primary,
                ),
                title = {
                    Text("Keyboard F Pratik")
                }
            )
        },
    ) { innerPadding ->
        (innerPadding)
    }
}