package tutorial.ar019.keyboardf

import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.compose.runtime.Composable
//import androidx.appcompat.app.AppCompatActivity.*
import androidx.compose.ui.platform.LocalContext

class Toasted {
    @Composable
    fun Toasted() {
    val baglam2 = LocalContext.current
    val text = "Yeni Bölum"
    val uzunlugu = Toast.LENGTH_SHORT
    
    val toast = Toast.makeText(baglam2, text, uzunlugu)
    toast.show()
    
    Toast.makeText(baglam2, text, uzunlugu)
    Log.d("Toast", "Toastda Problem yok")
    }
}
