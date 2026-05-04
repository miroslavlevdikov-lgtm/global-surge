package gbcorp.c242.globalsurge.hub.ui.viewmodel

import android.util.Patterns
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import gbcorp.c242.globalsurge.hub.data.entity.GLSRBookingEntity
import gbcorp.c242.globalsurge.hub.data.model.ServiceModel
import gbcorp.c242.globalsurge.hub.data.repository.GLSRBookingRepository
import gbcorp.c242.globalsurge.hub.data.repository.GLSRServiceRepository
import gbcorp.c242.globalsurge.hub.ui.state.GLSRDataUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import java.time.temporal.ChronoUnit

class GLSRCheckoutViewModel(
    private val bookingRepository: GLSRBookingRepository,
    private val serviceRepository: GLSRServiceRepository,
) : ViewModel() {
    private val _bookingState = MutableStateFlow<GLSRDataUiState<GLSRBookingEntity>>(GLSRDataUiState.Empty)
    val orderState: StateFlow<GLSRDataUiState<GLSRBookingEntity>>
        get() = _bookingState.asStateFlow()

    private val _bookedService = MutableStateFlow<ServiceModel?>(null)
    val bookedService: StateFlow<ServiceModel?>
        get() = _bookedService.asStateFlow()

    private val _emailInvalidState = MutableStateFlow(false)
    val emailInvalidState: StateFlow<Boolean>
        get() = _emailInvalidState.asStateFlow()

    var customerFirstName by mutableStateOf("")
        private set

    var customerLastName by mutableStateOf("")
        private set

    var customerEmail by mutableStateOf("")
        private set

    fun updateCustomerFirstName(input: String) {
        customerFirstName = input
    }

    fun updateCustomerLastName(input: String) {
        customerLastName = input
    }

    fun updateCustomerEmail(input: String) {
        customerEmail = input
        if (_emailInvalidState.value) {
            _emailInvalidState.value = false
        }
    }

    fun placeBooking(serviceId: Int) {
        viewModelScope.launch {
            if (isEmailValid()) {
                _emailInvalidState.update { false }
                val booking = GLSRBookingEntity(
                    serviceId = serviceId,
                    bookingNumber = generateBookingsNumber(),
                    customerFirstName = customerFirstName,
                    customerLastName = customerLastName,
                    customerEmail = customerEmail,
                    timestamp = LocalDateTime.now().truncatedTo(ChronoUnit.MINUTES),
                )

                bookingRepository.save(booking)
                _bookedService.update { serviceRepository.getById(serviceId) }
                _bookingState.update { GLSRDataUiState.Populated(data = booking) }
            } else {
                _emailInvalidState.update { true }
            }
        }
    }

    fun clearBookingState() {
        _bookingState.update { GLSRDataUiState.Empty }
        _bookedService.update { null }
    }

    private fun isEmailValid(): Boolean {
        return Patterns.EMAIL_ADDRESS.matcher(customerEmail).matches()
    }

    private fun generateBookingsNumber(): String {
        val chars = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz"
        return (1..8)
            .map { chars.random() }
            .joinToString("")
    }
}