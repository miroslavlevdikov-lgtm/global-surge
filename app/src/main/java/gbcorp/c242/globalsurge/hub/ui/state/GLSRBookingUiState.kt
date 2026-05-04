package gbcorp.c242.globalsurge.hub.ui.state

data class GLSRBookingUiState(
    val serviceName: String,
    val servicePrice: Double,
    val serviceImageUrl: String,
    val bookingNumber: String,
    val customerFirstName: String,
    val customerLastName: String,
    val timestamp: String,
)
