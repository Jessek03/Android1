
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.mybutton.ui.theme.MybuttonTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MybuttonTheme {
                MyScreen()
            }
        }
    }
}

@Composable
fun MyScreen() {
    var teksti by remember { mutableStateOf("Hei maailma!") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Button(onClick = {
            Log.d("MYBUTTON", "Klikattu!")   // <- tästä näet Logcatista että click tapahtuu
            teksti = "Nappi painettu!"
        }) {
            Text("Paina minua!")
        }

        Text(teksti)
    }
}