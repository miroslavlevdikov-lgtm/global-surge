package gbcorp.c242.globalsurge.hub.data.model

import androidx.annotation.DrawableRes

data class ArticleModel(
    val id: Int,
    val title: String,
    val description: String,
    val readingTime: String,
    @field:DrawableRes val imageRes: Int,
)
