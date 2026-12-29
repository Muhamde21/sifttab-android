package dev.sifttab.browser

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import dev.sifttab.browser.ui.browser.BrowserApp
import dev.sifttab.browser.ui.browser.BrowserViewModel
import dev.sifttab.browser.ui.theme.SiftTabTheme

class MainActivity : ComponentActivity() {
  private val vm: BrowserViewModel by viewModels()

  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge()
    handleIncomingIntent(intent)
    setContent {
      val state by vm.state.collectAsState()
      SiftTabTheme(darkTheme = state.settings.darkMode) {
        BrowserApp(vm = vm)
      }
    }
  }

  override fun onNewIntent(intent: Intent) {
    super.onNewIntent(intent)
    handleIncomingIntent(intent)
  }

  private fun handleIncomingIntent(intent: Intent?) {
    val data = intent?.dataString ?: return
    if (data.startsWith("http://", ignoreCase = true) || data.startsWith("https://", ignoreCase = true)) {
      vm.navigate(data)
    }
  }
}
