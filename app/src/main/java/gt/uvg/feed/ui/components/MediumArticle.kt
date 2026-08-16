package gt.uvg.feed.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import gt.uvg.feed.model.Article
import gt.uvg.feed.ui.theme.Purple40
import gt.uvg.feed.ui.theme.Purple80

@Composable
fun MediumArticle(
    article: Article,
    modifier: Modifier = Modifier
) {
    val circleColor = when (article.name) {
        "Isabella González" -> Color(0xFFF5A552)
        "Juan Pérez" -> Color(0xFF7CB7D8)
        else -> Color(0xFFC997BC)
    }

    Row(
        modifier = modifier.fillMaxWidth()
            .padding(
            horizontal = 16.dp,
            vertical = 12.dp
        )
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(20.dp)
                        .clip(CircleShape)
                        .background(circleColor)
                )

                Text(
                    text = article.name,
                    color = Purple40,
                    fontSize = 12.sp
                )
            }

            Text(
                text = article.title,
                fontSize = 18.sp
            )

            Text(
                text = article.resume,
                textAlign = TextAlign.Justify,
                fontSize = 13.sp
            )

            Text(
                text = "${article.readTime} min de lectura · ${article.date}",
                fontSize = 12.sp
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun MediumArticlePreview() {
    val name = "Ana Robles"
    val title = "Por qué su primera app se siente lenta"
    val resume = "Tres decisiones de arranque que nadie revisa hasta que ya es tarde."
    val readTime = 5
    val date = "12 dic"

    Row(
        modifier = Modifier.padding(
            horizontal = 16.dp,
            vertical = 12.dp
        )
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(20.dp)
                        .clip(CircleShape)
                        .background(Color(0xFFF5A552))
                )

                Text(
                    text = name,
                    color = Purple80,
                    fontSize = 12.sp
                )
            }

            Text(
                text = title,
                fontSize = 18.sp
            )

            Text(
                text = resume,
                textAlign = TextAlign.Justify,
                fontSize = 13.sp
            )

            Text(
                text = "$readTime min de lectura · $date",
                fontSize = 12.sp
            )
        }
    }
}