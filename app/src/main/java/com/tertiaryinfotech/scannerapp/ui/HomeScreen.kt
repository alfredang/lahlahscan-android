package com.tertiaryinfotech.scannerapp.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DocumentScanner
import androidx.compose.material.icons.filled.Inbox
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.tertiaryinfotech.scannerapp.R
import com.tertiaryinfotech.scannerapp.ScannerApplication
import com.tertiaryinfotech.scannerapp.ui.components.DocumentRow
import com.tertiaryinfotech.scannerapp.ui.components.SectionCard
import com.tertiaryinfotech.scannerapp.ui.components.TabTitle
import com.tertiaryinfotech.scannerapp.ui.theme.emberButtonColors
import com.tertiaryinfotech.scannerapp.vm.LibraryViewModel
import com.tertiaryinfotech.scannerapp.vm.ScannerViewModel

@Composable
fun HomeScreen(navController: NavHostController, scannerVm: ScannerViewModel) {
    val container = (LocalContext.current.applicationContext as ScannerApplication).container
    val libraryVm: LibraryViewModel = viewModel(factory = LibraryViewModel.Factory)
    val documents by libraryVm.documents.collectAsStateWithLifecycle()

    val launchCapture = rememberDocumentCapture { bitmaps ->
        scannerVm.beginNewDocument(bitmaps)
        navController.navigate(Routes.PREVIEW)
    }

    Scaffold { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            Hero()
            ScanButton(onClick = launchCapture)

            if (documents.isEmpty()) {
                EmptyHome()
            } else {
                Column {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text("Recent", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                        Spacer(Modifier.weight(1f))
                        TextButton(onClick = { navController.openTab(Routes.FILES) }) { Text("See All") }
                    }
                    SectionCard {
                        Column {
                            val recent = documents.take(5)
                            recent.forEachIndexed { index, doc ->
                                DocumentRow(
                                    doc = doc,
                                    storage = container.storage,
                                    onClick = { navController.navigate(Routes.detail(doc.document.id)) }
                                )
                                if (index < recent.lastIndex) HorizontalDivider()
                            }
                        }
                    }
                }
            }

            Text(
                "Powered by Tertiary Infotech Academy Pte Ltd",
                modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
                textAlign = TextAlign.Center,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

/** The LahLah hero banner: logo, name and tagline (mirrors iOS and LahLah Run). */
@Composable
private fun Hero() {
    Column(
        modifier = Modifier.fillMaxWidth().padding(top = 12.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Image(painterResource(R.drawable.lahlah_mark), contentDescription = null, modifier = Modifier.size(84.dp))
        TabTitle("LahLah Scan")
        Text(
            "Paper to PDF, right on your device.",
            style = MaterialTheme.typography.bodyMedium,
            textAlign = TextAlign.Center,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
private fun ScanButton(onClick: () -> Unit) {
    Button(
        onClick = onClick,
        shape = RoundedCornerShape(24.dp),
        colors = emberButtonColors(),
        elevation = ButtonDefaults.buttonElevation(defaultElevation = 4.dp),
        contentPadding = PaddingValues(vertical = 28.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Icon(Icons.Filled.DocumentScanner, contentDescription = null, modifier = Modifier.size(44.dp))
            Text("Scan Document", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
private fun EmptyHome() {
    SectionCard {
        Column(
            modifier = Modifier.fillMaxWidth().padding(vertical = 12.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Icon(
                Icons.Filled.Inbox,
                contentDescription = null,
                modifier = Modifier.size(40.dp),
                tint = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Text("No scans yet", style = MaterialTheme.typography.titleMedium)
            Text(
                "Tap Scan Document to create your first scan.",
                style = MaterialTheme.typography.bodyMedium,
                textAlign = TextAlign.Center,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
