package gbcorp.c242.globalsurge.hub.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import gbcorp.c242.globalsurge.hub.data.model.ServiceModel
import gbcorp.c242.globalsurge.hub.data.repository.GLSRArticleRepository
import gbcorp.c242.globalsurge.hub.data.repository.GLSRServiceRepository
import gbcorp.c242.globalsurge.hub.ui.state.GLSRServiceScreenUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class GLSRServiceViewModel(
    private val serviceRepository: GLSRServiceRepository,
    private val articleRepository: GLSRArticleRepository,
) : ViewModel() {
    private val _uiState = MutableStateFlow(GLSRServiceScreenUiState())
    val uiState: StateFlow<GLSRServiceScreenUiState>
        get() = _uiState.asStateFlow()

    init {
        observeData()
    }

    private fun observeData() {
        viewModelScope.launch {
            combine(
                serviceRepository.observeAll(),
                articleRepository.observeAll()
            ) { services, articles ->
                GLSRServiceScreenUiState(
                    articles = articles,
                    services = services,
                    isLoading = false
                )
            }.collect { state ->
                _uiState.update { state }
            }
        }
    }
}
