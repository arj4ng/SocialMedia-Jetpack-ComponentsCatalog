package de.syntax_institut.komponentenkatalog.ui.components

// app/src/main/java/de/syntax_institut/komponentenkatalog/ui/components/StoryItem.kt
// StoryItem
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
// TODO: ║        StoryItem.kt        ║
// TODO: ╚════════════════════════════╝

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.border
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import de.syntax_institut.komponentenkatalog.R
import de.syntax_institut.komponentenkatalog.ui.theme.KomponentenkatalogTheme

// TODO: ┏━ TASK #1.4 | #561
// TODO: ┗━ StoryItem

// Hier zeigt Komponente Storybild mit Namen
@Composable
fun StoryItem(
    imgResId: Int,
    userName: String,
    modifier: Modifier = Modifier,
    imageSize: Dp = 72.dp
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        CircleImage(
            imgResId = imgResId,
            size = imageSize
        )

        Text(
            text = userName,
            modifier = Modifier.padding(top = 8.dp),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurface,
            textAlign = TextAlign.Center
        )
    }
}

// TODO: ┏━ TASK #1.5 | #562
// TODO: ┗━ Story Item Kreis

// Hier zeigt Komponente Storybild mit buntem Ring
@Composable
fun StoryItemRing(
    imgResId: Int,
    userName: String,
    modifier: Modifier = Modifier,
    imageSize: Dp = 78.dp
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .size(imageSize)
                .border(
                    width = 4.dp,
                    brush = Brush.sweepGradient(
                        listOf(
                            Color(0xFFF9CE34),
                            Color(0xFFEE2A7B),
                            Color(0xFF6228D7),
                            Color(0xFFF9CE34)
                        )
                    ),
                    shape = CircleShape
                )
                .padding(4.dp),
            contentAlignment = Alignment.Center
        ) {
            Box(
                modifier = Modifier
                    .size(imageSize - 8.dp)
                    .background(
                        color = MaterialTheme.colorScheme.surface,
                        shape = CircleShape
                    )
                    .padding(3.dp),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(id = imgResId),
                    contentDescription = "Profilbild",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .size(imageSize - 14.dp)
                        .clip(CircleShape)
                )
            }
        }

        Text(
            text = userName,
            modifier = Modifier.padding(top = 8.dp),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurface,
            textAlign = TextAlign.Center
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun StoryItemRingPreview() {
    KomponentenkatalogTheme {
        StoryItemRing(
            imgResId = R.drawable.arjang_profile,
            userName = "Arjang",
            modifier = Modifier.padding(16.dp)
        )
    }
}
