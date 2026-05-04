package gbcorp.c242.globalsurge.hub.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import gbcorp.c242.globalsurge.hub.data.model.ServiceModel
import gbcorp.c242.globalsurge.hub.data.repository.GLSRServiceRepository
import gbcorp.c242.globalsurge.hub.ui.state.GLSRDataUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class GLSRServiceDetailsViewModel(
    private val serviceRepository: GLSRServiceRepository,
) : ViewModel() {
    private val _serviceState = MutableStateFlow<GLSRDataUiState<ServiceModel>>(GLSRDataUiState.Initial)
    val serviceState: StateFlow<GLSRDataUiState<ServiceModel>>
        get() = _serviceState.asStateFlow()

    fun getServiceById(id: Int) {
        viewModelScope.launch {
            serviceRepository.observeById(id).collect { service ->
                _serviceState.update {
                    GLSRDataUiState.from(service)
                }
            }
        }
    }
}