package vn.mamoi.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import vn.mamoi.app.ui.MamOiApp
import vn.mamoi.app.ui.theme.MamOiTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MamOiTheme {
                MamOiApp()
            }
        }
    }
}
