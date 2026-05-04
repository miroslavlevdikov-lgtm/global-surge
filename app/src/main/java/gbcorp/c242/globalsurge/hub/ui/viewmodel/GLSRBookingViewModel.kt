package gbcorp.c242.globalsurge.hub.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import gbcorp.c242.globalsurge.hub.data.repository.GLSRBookingRepository
import gbcorp.c242.globalsurge.hub.data.repository.GLSRServiceRepository
import gbcorp.c242.globalsurge.hub.ui.state.GLSRBookingUiState
import gbcorp.c242.globalsurge.hub.ui.state.GLSRDataUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.time.format.DateTimeFormatter

class GLSRBookingViewModel(
    private val bookingRepository: GLSRBookingRepository,
    private val serviceRepository: GLSRServiceRepository,
) : ViewModel() {
    private val formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm:ss")

    private val _bookingsState =
        MutableStateFlow<GLSRDataUiState<List<GLSRBookingUiState>>>(GLSRDataUiState.Initial)
    val bookingsState: StateFlow<GLSRDataUiState<List<GLSRBookingUiState>>>
        get() = _bookingsState.asStateFlow()

    init {
        observeBookings()
    }

    private fun observeBookings() {
        viewModelScope.launch {
            bookingRepository.observeAll().collect { bookings ->
                val mapped = bookings.mapNotNull { booking ->
                    serviceRepository.getById(booking.serviceId)?.let { service ->
                        GLSRBookingUiState(
                            serviceName = service.name,
                            servicePrice = service.price,
                            serviceImageRes = service.imageRes,
                            bookingNumber = booking.bookingNumber,
                            customerFirstName = booking.customerFirstName,
                            customerLastName = booking.customerLastName,
                            timestamp = booking.timestamp.format(formatter)
                        )
                    }
                }

                _bookingsState.update {
                    GLSRDataUiState.from(mapped)
                }
            }
        }
    }

    fun cancelBooking(bookingNumber: String) {
        viewModelScope.launch {
            bookingRepository.deleteByBookingNumber(bookingNumber)
        }
    }
}