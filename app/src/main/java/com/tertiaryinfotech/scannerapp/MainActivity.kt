package com.tertiaryinfotech.scannerapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.tertiaryinfotech.scannerapp.settings.AppSettings
import com.tertiaryinfotech.scannerapp.ui.AppNav
import com.tertiaryinfotech.scannerapp.ui.theme.LahLahScanTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val store = (application as ScannerApplication).container.settings
        setContent {
            // Null until the saved theme is read, so a dark app never flashes light first.
            val settings: AppSettings? by store.settings.collectAsStateWithLifecycle(initialValue = null)
            settings?.let { LahLahScanTheme(it.appearance) { AppNav() } }
        }
    }
}
