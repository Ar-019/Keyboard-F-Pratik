package tutorial.ar019.keyboardf

import android.os.Bundle
import android.speech.tts.TextToSpeech
import android.speech.tts.TextToSpeech.Engine
import android.speech.tts.TextToSpeech.OnInitListener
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
import android.widget.Toast
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.MutableTransitionState
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement.HorizontalOrVertical
import androidx.compose.material3.TextField
// import androidx.compose.foundation.layout.BoxScopeInstance.align
import androidx.compose.ui.Alignment.Horizontal
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.tooling.preview.Preview
import kotlin.arrayOf
import kotlin.text.toBoolean
import tutorial.ar019.keyboardf.ui.theme.KeyboardTheme
import tutorial.ar019.keyboardf.Toasted

class MainActivity() : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Android 15 and later draw the app under the status and navigation bars. This picks bar
        // icons that stay readable, and safeDrawingPadding keeps the content clear of the bars.
        enableEdgeToEdge()
        setContent {
            // var levelstringconvert = (level[levelnumber])
            KeyboardTheme(dynamicColor = true) {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Column(Modifier.safeDrawingPadding()
                        .fillMaxSize()
                        .padding(48.dp),
                        verticalArrangement = Arrangement.spacedBy(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally, ) {
                        //  dugmerandom(onClick = { randomValues })
                        Yazıyazma()
                    }
                }
            }
        }
    }
}

@Composable
fun Yazıyazma() {
    //var yazilan by remember { mutableStateOf("") }
    var yazi by remember { mutableStateOf("") }
    var levelnumber by remember {mutableStateOf(0)}
    var ttscontext = LocalContext.current
    //var textToSpeech = TextToSpeech(ttscontext, TextToSpeech.OnInitListener(ttscontext))
    //var ttsengine: Engine = ACTION_GET_SAMPLE_TEXT
    //var listener: OnInitListener = 
    if (levelnumber > 5) {
        levelnumber--
    }
    if (levelnumber < 0) {
        levelnumber++
    }
    // val randomValues = levelnumber(Random(0))
    var level = arrayOf(
        "kkk aaa kkk aaa kkk aaa kk aaa kka aak kka aka kak aaa kkk aaa kkk aa kkk aak kka aak kak aka", // 0
        "eee mmm ee mm mm ee em em me me eme mem eme me eme mmm eee eem mme eme mem mme eme em mm ee eme ee mm", // 1
        "iii lll iii lll iii lll ii lli iil lil ili lli lil lll iii iil lli lli ili lil lii ill li il ll il li", // 2
        "yyy uuu şşş uuu yyy şşş uuu uşy uyş uuy yuu şuy yu uyu yuy şuy şşy şyş şyy uşy şyu şy yş uş yu uşy uy", // 3
        "üüü ttt üüü ttt ttt üüü ttt üüü üt tü tü üt tüt üt ttt üüü tüt ütü ttü üüt ütü tüt tt üü tt üü tüt üt", // 4
        "kkk aaa mmm eee lll iii yyy uuu şşş üüü ttt ak kaa em me il li uy yu uş şu akem iluy şşil emüt ak eim ilm emm uyyş ilm iuae ktü emil ütui aylş şuim kilu", // 5
        "dd", // 6
        "Yukleniyor" // 7
    )
    var levelnumberstring = "$level"
    if (levelnumberstring == yazi) {
        levelnumber++
    }
    // var labeltext by remember { mutableStateOf("")
    Text(level[levelnumber])
    
    TextField(
        value = yazi,
        onValueChange = { yazi = it },
        // label = {Text(labeltext)},
    )
    Card {
        Text(yazi)
    }
    Row {
    dugme(onClick = { levelnumber++ })
    dugme2(onClick = { levelnumber-- })
    }
    
    dugme(onClick = {
    TextToSpeech(ttscontext, OnInitListener { yazi }, Engine.INTENT_ACTION_TTS_SERVICE )
    //TextToSpeech.Engine.INTENT_ACTION_TTS_SERVICE
    }
    )
}

@Composable
fun dugme(onClick: () -> Unit) {
    Row(Modifier.safeDrawingPadding(),
        horizontalArrangement = Arrangement.Start,
    ) {
        TextButton(onClick = { onClick() },
        ) {
            Text("Level Change ++")
        }
    }
}

@Composable
fun dugme2(onClick: () -> Unit) {
    Row(Modifier.safeDrawingPadding(),
        horizontalArrangement = Arrangement.Start,
    ) {
        TextButton(onClick = { onClick() },
        ) {
            Text("Level Change --")
        }
    }
}

@Composable
fun Tts(onClick: () -> Unit) {
    Column {
        Button(onClick = {},
        ) {
            Text("Text To Speech")
        }
    }
}


//@Preview(showSystemUi = true)
//@Composable
//fun Preview() {
//    Column {
   // Yazıyazma()
   // }
//}
// fun lengthString(maybeString: String?): Int? = maybeString?.length

// fun wtf(tag: String?, msg: String?, tr: Throwable?) {
// }
