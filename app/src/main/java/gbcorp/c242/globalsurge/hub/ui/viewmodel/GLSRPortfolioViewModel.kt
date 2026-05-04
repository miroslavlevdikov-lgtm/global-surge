package gbcorp.c242.globalsurge.hub.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import gbcorp.c242.globalsurge.hub.data.model.PortfolioModel
import gbcorp.c242.globalsurge.hub.data.repository.GLSRPortfolioRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class GLSRPortfolioViewModel(
    private val portfolioRepository: GLSRPortfolioRepository
) : ViewModel() {
    private val _portfolioState = MutableStateFlow<List<PortfolioModel>>(emptyList())
    val portfolioState: StateFlow<List<PortfolioModel>>
        get() = _portfolioState.asStateFlow()

    init {
        observePortfolio()
    }

    private fun observePortfolio() {
        viewModelScope.launch {
            portfolioRepository.observeAll().collect { cases ->
                _portfolioState.update { cases }
            }
        }
    }
}
