package gbcorp.c242.globalsurge.hub.ui.composable.screen.service

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import gbcorp.c242.globalsurge.hub.R
import gbcorp.c242.globalsurge.hub.ui.viewmodel.GLSRServiceViewModel
import org.koin.androidx.compose.koinViewModel

@Composable
fun ServiceScreen(
    modifier: Modifier = Modifier,
    viewModel: GLSRServiceViewModel = koinViewModel(),
    onNavigateToServiceDetails: (serviceId: Int) -> Unit,
    onNavigateToArticleDetails: (articleId: Int) -> Unit,
) {
    val uiState by viewModel.uiState.collectAsState()

    if (uiState.isLoading) {
        Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            CircularProgressIndicator()
        }
    } else {
        ServicesContent(
            uiState = uiState,
            modifier = modifier,
            onNavigateToServiceDetails = onNavigateToServiceDetails,
            onNavigateToArticleDetails = onNavigateToArticleDetails,
        )
    }
}

@Composable
private fun ServicesContent(
    uiState: gbcorp.c242.globalsurge.hub.ui.state.GLSRServiceScreenUiState,
    modifier: Modifier = Modifier,
    onNavigateToServiceDetails: (serviceId: Int) -> Unit,
    onNavigateToArticleDetails: (articleId: Int) -> Unit,
) {
    val pagerState = rememberPagerState(pageCount = { uiState.articles.size })

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(bottom = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(MaterialTheme.colorScheme.primaryContainer)
                    .padding(horizontal = 20.dp, vertical = 20.dp)
            ) {
                Column {
                    Text(
                        text = "Expert Advisory",
                        style = MaterialTheme.typography.headlineSmall,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                    Text(
                        text = "Insight-led strategies for market leaders",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.75f)
                    )
                }
            }
        }

        item {
            Column(modifier = Modifier.padding(top = 4.dp)) {
                HorizontalPager(
                    state = pagerState,
                    modifier = Modifier.fillMaxWidth(),
                    contentPadding = PaddingValues(horizontal = 20.dp),
                    pageSpacing = 12.dp
                ) { pageIndex ->
                    val article = uiState.articles[pageIndex]
                    ArticleItem(
                        article = article,
                        pageIndicator = "${pageIndex + 1} / ${uiState.articles.size}",
                        onClick = { onNavigateToArticleDetails(article.id) }
                    )
                }
            }
        }

        item {
            Text(
                text = stringResource(R.string.our_services_label),
                modifier = Modifier.padding(horizontal = 20.dp, vertical = 8.dp),
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onBackground
            )
        }

        items(uiState.services) { service ->
            ServiceItem(
                service = service,
                modifier = Modifier.padding(horizontal = 20.dp),
                onNavigateToServiceDetails = onNavigateToServiceDetails
            )
        }
    }
}