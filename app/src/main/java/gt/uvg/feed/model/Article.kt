package gt.uvg.feed.model

data class Article(
    val name: String,
    val resume: String,
    val date: String,
    val title: String,
    val readTime: Int,
    val isAuthorFollowed: Boolean = false,
    val isFeatured: Boolean = false
)
