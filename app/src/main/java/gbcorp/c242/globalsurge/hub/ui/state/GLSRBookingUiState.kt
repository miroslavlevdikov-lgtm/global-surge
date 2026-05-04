package gbcorp.c242.globalsurge.hub.ui.state

import androidx.annotation.DrawableRes

data class GLSRBookingUiState(
    val serviceName: String,
    val servicePrice: Double,
    @field:DrawableRes val serviceImageRes: Int,
    val bookingNumber: String,
    val customerFirstName: String,
    val customerLastName: String,
    val timestamp: String,
)