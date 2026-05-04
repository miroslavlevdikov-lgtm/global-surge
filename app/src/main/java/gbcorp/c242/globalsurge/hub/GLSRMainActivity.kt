package gbcorp.c242.globalsurge.hub

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import gbcorp.c242.globalsurge.hub.ui.composable.approot.GLSRApp
import gbcorp.c242.globalsurge.hub.ui.theme.GLSRTheme

class GLSRMainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GLSRTheme {
                GLSRApp()
            }
        }
    }
}