package gt.uvg.feed.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import gt.uvg.feed.data.ArticleRepository
import gt.uvg.feed.ui.components.FeedHeader
import gt.uvg.feed.ui.components.MediumArticle

@Composable
fun FeedScreen(
    modifier: Modifier = Modifier
) {
    val articles = ArticleRepository.getList()

    var searchQuery by rememberSaveable {
        mutableStateOf("")
    }

    var showShortReadsOnly by rememberSaveable {
        mutableStateOf(false)
    }

    var selectedTab by rememberSaveable {
        mutableStateOf("Para ti")
    }

    var applauseCount by remember {
        mutableStateOf(0)
    }

    // Lista derivada, sin mutableState, del estado actual.
    val filteredArticles = articles.filter { article ->

        val matchesSearch =
            article.title.contains(
                searchQuery,
                ignoreCase = true
            ) ||
                    article.name.contains(
                        searchQuery,
                        ignoreCase = true
                    )

        val matchesShortRead =
            !showShortReadsOnly || article.readTime <= 5

        val matchesTab = when (selectedTab) {
            "Siguiendo" -> article.isAuthorFollowed
            "Destacados" -> article.isFeatured
            else -> true
        }

        matchesSearch &&
                matchesShortRead &&
                matchesTab
    }

    val resultCount = filteredArticles.size

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {

        FeedHeader(
            selectedTab = selectedTab,
            onTabSelected = { newTab ->
                selectedTab = newTab
            }
        )

        OutlinedTextField(
            value = searchQuery,
            onValueChange = { newQuery ->
                searchQuery = newQuery
            },
            placeholder = {
                Text("Buscar por título o autor")
            },
            singleLine = true,
            modifier = Modifier
                .fillMaxWidth()
                .padding(
                    horizontal = 16.dp,
                    vertical = 8.dp
                )
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Switch(
                checked = showShortReadsOnly,
                onCheckedChange = { checked ->
                    showShortReadsOnly = checked
                }
            )

            Text(
                text = "Solo lecturas cortas",
                modifier = Modifier.padding(start = 8.dp)
            )
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(
                    horizontal = 16.dp,
                    vertical = 8.dp
                ),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {

            Text(
                text = if (resultCount == 1) {
                    "1 resultado"
                } else {
                    "$resultCount resultados"
                }
            )

            OutlinedButton(
                onClick = {
                    applauseCount++
                }
            ) {
                Text(
                    text = "Aplaudir · $applauseCount"
                )
            }
        }

        // Resultados
        if (filteredArticles.isEmpty()) {

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(32.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "No se encontraron artículos"
                )

                Text(
                    text = "Cambia la pestaña, la búsqueda o el filtro."
                )
            }

        } else {

            filteredArticles.forEach { article ->
                MediumArticle(
                    article = article
                )
            }
        }
    }
}

@Preview(
    showBackground = true,
    showSystemUi = true
)
@Composable
fun FeedScreenPreview() {
    FeedScreen()
}