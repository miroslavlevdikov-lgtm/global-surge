package gbcorp.c242.globalsurge.hub.data.model

import androidx.annotation.DrawableRes

data class ServiceModel(
    val id: Int,
    val name: String,
    val description: String,
    val price: Double,
    @field:DrawableRes val imageRes: Int,
)
