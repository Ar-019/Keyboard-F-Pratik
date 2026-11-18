package tutorial.ar019.keyboardf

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
import kotlin.random.Random
import tutorial.ar019.keyboardf.ui.theme.KeyboardTheme

class MainActivity(levelstringconvert: String) : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Android 15 and later draw the app under the status and navigation bars. This picks bar
        // icons that stay readable, and safeDrawingPadding keeps the content clear of the bars.
        enableEdgeToEdge()
        setContent {
            var levelnumber by remember {mutableStateOf(0)}
            var yazım by remember {mutableStateOf("")}
            var labeltexts by remember {mutableStateOf("")}
           // val randomValues = levelnumber(Random(0))
            var level = arrayOf(
                "kkk aaa kkk aaa kkk aaa kk aaa kka aak kka aka kak aaa kkk aaa kkk aa kkk aak kka aak kak aka", // 0
                "eee mmm ee mm mm ee em em me me eme mem eme me eme mmm eee eem mme eme mem mme eme em mm ee eme ee mm", // 1
                "iii lll iii lll iii lll ii lli iil lil ili lli lil lll iii iil lli lli ili lil lii ill li il ll il li", // 2
                "yyy uuu şşş uuu yyy şşş uuu uşy uyş uuy yuu şuy yu uyu yuy şuy şşy şyş şyy uşy şyu şy yş uş yu uşy uy", // 3
                "üüü ttt üüü ttt ttt üüü ttt üüü üt tü tü üt tüt üt ttt üüü tüt ütü ttü üüt ütü tüt tt üü tt üü tüt üt", // 4
                "kkk aaa mmm eee lll iii yyy uuu şşş üüü ttt ak kaa em me il li uy yu uş şu akem iluy şşil emüt ak eim ilm emm uyyş ilm iuae ktü emil ütui aylş şuim kilu", // 5
                "", // 6
                "Yukleniyor" // 7
            )
          // var levelstringconvert = (level[levelnumber]) 
            if (levelnumber > 5) {
                levelnumber--
            }
            if (levelnumber < 0) {
                levelnumber++
            }
            KeyboardTheme(dynamicColor = false) {
             Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
            Column(modifier = Modifier
            .fillMaxSize()
            .padding(48.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,) {
                   Text(level[levelnumber])
                    dugme(onClick = { levelnumber++ })
                    dugme2(onClick = { levelnumber-- })
                  //  dugmerandom(onClick = { randomValues })
                    Yazıyazma(yazı = yazım, labeltext = labeltexts)
             }
            }
           }
          }
         }
        }
        


@Composable
fun Yazıyazma(yazı: String, labeltext: String) {
    var yazı by remember { mutableStateOf("") }
    var labeltext by remember { mutableStateOf("")}
    TextField(
        value = yazı,
        onValueChange = { yazı = it },
        label = {Text(labeltext)},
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