package gt.uvg.feed.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import gt.uvg.feed.data.ArticleRepository
import gt.uvg.feed.ui.components.FeedHeader
import gt.uvg.feed.ui.components.MediumArticle

@Preview(showSystemUi = true)
@Composable
fun FeedScreen(
    modifier: Modifier = Modifier
) {
    val articles = ArticleRepository.getList()

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {
        FeedHeader()

        articles.forEach { article ->
            MediumArticle(
                article = article
            )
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