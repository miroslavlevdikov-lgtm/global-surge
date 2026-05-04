package gbcorp.c242.globalsurge.hub.data.model

import androidx.annotation.DrawableRes

data class PortfolioModel(
    val id: Int,
    val title: String,
    val companyName: String,
    val description: String,
    val fullText: String,
    val keyIndicators: List<Pair<String, String>>, // Label to value
    @field:DrawableRes val imageRes: Int,
)
