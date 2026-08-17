package gt.uvg.feed.data

import gt.uvg.feed.model.Article

object ArticleRepository {
    fun getList() = listOf<Article>(
        Article(
            name = "Wellington Quiw",
            title = "El impacto del baloncesto en la cultura popular",
            resume = "Con el paso del tiempo, el baloncesto ha influido de gran manera a lo que se le conoce como cultura popular o pop.",
            readTime = 4,
            date = "13 ene",
            isAuthorFollowed = true,
            isFeatured = false
        ),
        Article(
            name = "Isabella González",
            title = "Debido a esto, es que aumentan los casos de Alzhaimer",
            resume = "Estudios han demostrado que realizar actividades demandantes para el cerebro ayuda a reducir el riesgo de tener esta enfermedad.",
            readTime = 8,
            date = "5 dic",
            isAuthorFollowed = false,
            isFeatured = true
        ),
        Article(
            name = "Juan Pérez",
            title = "La controversia generada por el mundial",
            resume = "El mundial recién terminado está lleno de controversias y teorías generadas por los fanáticos.",
            readTime = 6,
            date = "19 feb",
            isAuthorFollowed = true,
            isFeatured = true
        )
    )
}