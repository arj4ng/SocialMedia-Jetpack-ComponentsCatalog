package de.syntax_institut.komponentenkatalog.ui.components

// app/src/main/java/de/syntax_institut/komponentenkatalog/ui/components/AppNameText.kt
// AppNameText
//
// Created by Arjang Khademi on 18.06.2026
/*
  ╔════════════════════════════════════════════════════════╗
  ║  █████╗ ██████╗      ██╗ ██╗  ██╗ ███╗   ██╗  ██████╗  ║
  ║ ██╔══██╗██╔══██╗     ██║ ██║  ██║ ████╗  ██║ ██╔════╝  ║
  ║ ███████║██████╔╝     ██║ ███████║ ██╔██╗ ██║ ██║  ███╗ ║
  ║ ██╔══██║██╔══██╗██   ██║ ╚════██║ ██║╚██╗██║ ██║   ██║ ║
  ║ ██║  ██║██║  ██║╚█████╔╝      ██║ ██║ ╚████║ ╚██████╔╝ ║
  ║ ╚═╝  ╚═╝╚═╝  ╚═╝ ╚════╝       ╚═╝ ╚═╝  ╚═══╝  ╚═════╝  ║
  ╚═════════════════════════════════════════ [ DEV TAG ] ══╝
*/

// TODO: ╔══ [ Komponentenkatalog ] ══╗
// TODO: ║       AppNameText.kt       ║
// TODO: ╚════════════════════════════╝

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import de.syntax_institut.komponentenkatalog.ui.theme.KomponentenkatalogTheme

// TODO: ┏━ TASK #1.1 | #558
// TODO: ┗━ AppNameText

// Hier zeigt Komponente App Namen als Titel
@Composable
fun AppNameText(
    modifier: Modifier = Modifier,
    title: String = "FotoFreunde"
) {
    Text(
        text = title,
        modifier = modifier.fillMaxWidth(),
        style = MaterialTheme.typography.headlineLarge.copy(
            fontFamily = FontFamily.Cursive,
            fontWeight = FontWeight.ExtraBold,
            fontSize = 34.sp,
            letterSpacing = 1.5.sp
        ),
        color = MaterialTheme.colorScheme.primary,
        textAlign = TextAlign.Center
    )
}

@Preview(showBackground = true)
@Composable
private fun AppNameTextPreview() {
    KomponentenkatalogTheme {
        AppNameText(
            modifier = Modifier.padding(16.dp)
        )
    }
}
