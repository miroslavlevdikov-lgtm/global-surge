package gbcorp.c242.globalsurge.hub.ui.state

import gbcorp.c242.globalsurge.hub.data.model.ArticleModel
import gbcorp.c242.globalsurge.hub.data.model.ServiceModel

data class GLSRServiceScreenUiState(
    val articles: List<ArticleModel> = emptyList(),
    val services: List<ServiceModel> = emptyList(),
    val isLoading: Boolean = true,
)
