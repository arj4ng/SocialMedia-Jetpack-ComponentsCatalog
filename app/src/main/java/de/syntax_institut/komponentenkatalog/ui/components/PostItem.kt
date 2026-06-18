package de.syntax_institut.komponentenkatalog.ui.components

// app/src/main/java/de/syntax_institut/komponentenkatalog/ui/components/PostItem.kt
// PostItem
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
// TODO: ║        PostItem.kt         ║
// TODO: ╚════════════════════════════╝

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import de.syntax_institut.komponentenkatalog.R
import de.syntax_institut.komponentenkatalog.ui.theme.KomponentenkatalogTheme

// TODO: ┏━ TASK #2.3 | #567
// TODO: ┗━ PostItem

// Hier zeigt Komponente kompletten Social Media Post
@Composable
fun PostItem(
    profileImgResId: Int,
    postImgResId: Int,
    userName: String,
    postTime: String,
    captionText: String,
    likeCount: String,
    commentCount: String,
    shareCount: String,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(28.dp),
        tonalElevation = 6.dp,
        color = MaterialTheme.colorScheme.surfaceContainerLow
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    CircleImage(
                        imgResId = profileImgResId,
                        size = 46.dp
                    )

                    Column {
                        Text(
                            text = userName,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )

                        Text(
                            text = postTime,
                            modifier = Modifier.padding(top = 2.dp),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                Text(
                    text = "•••",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Text(
                text = captionText,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface
            )

            Image(
                painter = painterResource(id = postImgResId),
                contentDescription = "Post Bild",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(260.dp)
                    .clip(RoundedCornerShape(22.dp))
            )

            PostInfoRow(
                likeCount = likeCount,
                commentCount = commentCount,
                shareCount = shareCount
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun PostItemPreview() {
    KomponentenkatalogTheme {
        PostItem(
            profileImgResId = R.drawable.arjang_profile,
            postImgResId = R.drawable.florian_olivo_4hbj_eymz1o_unsplash,
            userName = "Arjang Khademi",
            postTime = "Vor 12 Minuten",
            captionText = "Neuer Look, neuer Feed, neue Ideen für nächste App Screens.",
            likeCount = "2,1 Tsd.",
            commentCount = "184",
            shareCount = "29",
            modifier = Modifier.padding(16.dp)
        )
    }
}
