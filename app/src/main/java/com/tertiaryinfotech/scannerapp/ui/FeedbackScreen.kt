package com.tertiaryinfotech.scannerapp.ui

import android.content.ActivityNotFoundException
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.unit.dp
import com.tertiaryinfotech.scannerapp.ui.components.TabTitle
import com.tertiaryinfotech.scannerapp.ui.theme.emberButtonColors

/** +65 8866 6375 in wa.me format: country code, no "+" or spaces. */
private const val WHATSAPP_NUMBER = "6588666375"

/** Feedback tab: a title and message, sent by the user from a pre-filled WhatsApp chat (mirrors iOS). */
@Composable
fun FeedbackScreen() {
    val context = LocalContext.current
    var title by rememberSaveable { mutableStateOf("") }
    var message by rememberSaveable { mutableStateOf("") }
    val shape = RoundedCornerShape(14.dp)
    val card = MaterialTheme.colorScheme.surfaceContainer
    val fieldColors = OutlinedTextFieldDefaults.colors(
        focusedContainerColor = card,
        unfocusedContainerColor = card,
        unfocusedBorderColor = MaterialTheme.colorScheme.outlineVariant
    )
    val sentences = KeyboardOptions(capitalization = KeyboardCapitalization.Sentences)

    Scaffold { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .imePadding()
                .verticalScroll(rememberScrollState())
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            TabTitle("Feedback")
            Text(
                "We'd love your feedback on LahLah Scan. Send it over WhatsApp and we'll get back to you.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            OutlinedTextField(
                value = title,
                onValueChange = { title = it },
                label = { Text("Title") },
                placeholder = { Text("e.g. Feature request") },
                singleLine = true,
                shape = shape,
                colors = fieldColors,
                keyboardOptions = sentences,
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = message,
                onValueChange = { message = it },
                label = { Text("Message") },
                placeholder = { Text("Your message…") },
                shape = shape,
                colors = fieldColors,
                keyboardOptions = sentences,
                modifier = Modifier.fillMaxWidth().heightIn(min = 180.dp)
            )
            Button(
                onClick = {
                    val body = listOf(title.trim().let { if (it.isEmpty()) "" else "*$it*" }, message.trim())
                        .filter { it.isNotEmpty() }
                        .joinToString("\n")
                    val uri = Uri.parse("https://wa.me/$WHATSAPP_NUMBER?text=${Uri.encode(body)}")
                    try {
                        context.startActivity(Intent(Intent.ACTION_VIEW, uri))
                    } catch (_: ActivityNotFoundException) {
                        Toast.makeText(context, "No app can open WhatsApp links", Toast.LENGTH_LONG).show()
                    }
                },
                enabled = title.isNotBlank() || message.isNotBlank(),
                shape = RoundedCornerShape(18.dp),
                colors = emberButtonColors(),
                modifier = Modifier.fillMaxWidth().height(56.dp)
            ) {
                Icon(Icons.AutoMirrored.Filled.Send, contentDescription = null)
                Spacer(Modifier.width(10.dp))
                Text("Send via WhatsApp", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            }
        }
    }
}
